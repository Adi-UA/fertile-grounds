package com.fertilegrounds.entity;

import com.fertilegrounds.fairy.FairyVisit;
import com.fertilegrounds.item.JarredFairyItem;
import com.fertilegrounds.util.ModCriteria;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

/**
 * A tiny flying edamame pod that visits a crop at night, fully grows the patch around it, then
 * flies away. All of its behavior lives in {@link VisitCropGoal}; this class only sets up how it
 * moves and makes it harmless and temporary.
 */
public class BeanFairy extends PathfinderMob {

  @Nullable private FairyVisit visit;

  private boolean finishedGrowing;

  /** Ticks since a bottle caught this fairy, or 0 if it hasn't been caught. */
  private int caughtTicks;

  /** How long a caught fairy takes to shrink into the bottle before it disappears. */
  private static final int SHRINK_TICKS = 6;

  /** {@link #caughtTicks} as players see it, so their renderer draws the fairy shrinking. */
  private static final EntityDataAccessor<Integer> DATA_CAUGHT_TICKS =
      SynchedEntityData.defineId(BeanFairy.class, EntityDataSerializers.INT);

  /** The lowest Y this fairy may reach, or null for no limit (see {@link #keepAbove}). */
  @Nullable private Double floorY;

  /** Where a Fairy Grove builder flies, or null for a fairy on a crop visit. */
  @Nullable private Vec3 groveTarget;

  /**
   * In-air push per tick while darting from a player. Vanilla's 0.02 tops out at 1.7 blocks a
   * second, which a walking player (4.3) catches; this reaches about 4.4.
   */
  private static final float DART_FLYING_SPEED = 0.055F;

  private boolean darting;

  public BeanFairy(final EntityType<? extends BeanFairy> type, final Level level) {
    super(type, level);
    // Flies like vanilla's Allay: steers straight to a point and hovers there.
    this.moveControl = new FlyingMoveControl(this, 20, true);
    this.setNoGravity(true);
  }

  @Override
  protected void defineSynchedData() {
    super.defineSynchedData();
    this.entityData.define(DATA_CAUGHT_TICKS, 0);
  }

  /**
   * Flies through blocks, the same way vanilla's Vex does, so a fairy can reach crops under a roof
   * or behind a wall instead of getting stuck against them.
   */
  @Override
  public void tick() {
    this.noPhysics = true;
    super.tick();
    this.noPhysics = false;
    // Nothing stops a fly-through-blocks mob sinking into the ground, so the floor holds it.
    if (this.floorY != null && this.getY() < this.floorY) {
      this.setPos(this.getX(), this.floorY, this.getZ());
      final Vec3 motion = this.getDeltaMovement();
      this.setDeltaMovement(motion.x, Math.max(0, motion.y), motion.z);
    }
    if (this.caughtTicks > 0) {
      shrinkIntoBottle();
    }
  }

  /**
   * Shrinks a caught fairy, synced to players so the renderer draws it smaller, then removes it
   * once it has fit into the bottle.
   */
  private void shrinkIntoBottle() {
    this.caughtTicks++;
    this.entityData.set(DATA_CAUGHT_TICKS, this.caughtTicks);
    if (this.caughtTicks >= SHRINK_TICKS) {
      this.discard();
    }
  }

  /** The model's size while shrinking into a bottle: 1 at full size, 0 once inside. */
  public float bottleScale() {
    return 1.0F - (float) this.entityData.get(DATA_CAUGHT_TICKS) / SHRINK_TICKS;
  }

  /** True once the fairy has grown its patch, while it lingers and leaves. */
  public boolean hasFinishedGrowing() {
    return this.finishedGrowing;
  }

  void markFinishedGrowing() {
    this.finishedGrowing = true;
  }

  /** Never lets the fairy sink below {@code y}. Used over open-sky crops, not covered ones. */
  public void keepAbove(final double y) {
    this.floorY = y;
  }

  /**
   * True for a Fairy Grove builder, which flies to {@link #setGroveTarget} instead of visiting a
   * crop. Builders never finish growing, so they can't be caught.
   */
  public boolean isGroveBuilder() {
    return this.groveTarget != null;
  }

  @Nullable
  Vec3 getGroveTarget() {
    return this.groveTarget;
  }

  public void setGroveTarget(final Vec3 target) {
    this.groveTarget = target;
  }

  /** Sets whether the fairy is darting away from a player, which makes it fly faster. */
  void setDarting(final boolean darting) {
    this.darting = darting;
  }

  /** Flies faster while darting, so a walking player can't catch it without sneaking. */
  @Override
  protected float getFlyingSpeed() {
    return this.darting ? DART_FLYING_SPEED : super.getFlyingSpeed();
  }

  public static AttributeSupplier.Builder createAttributes() {
    return Mob.createMobAttributes()
        .add(Attributes.MAX_HEALTH, 4.0)
        .add(Attributes.FLYING_SPEED, 0.3)
        .add(Attributes.MOVEMENT_SPEED, 0.3);
  }

  /** Eyes low in the small body, to match the hitbox. */
  @Override
  protected float getStandingEyeHeight(final Pose pose, final EntityDimensions dimensions) {
    return 0.2F;
  }

  @Override
  protected void registerGoals() {
    this.goalSelector.addGoal(0, new BuildGroveGoal(this));
    this.goalSelector.addGoal(1, new VisitCropGoal(this));
  }

  /** The visit this fairy is on. Unset for a fairy from a spawn egg, which picks a crop itself. */
  @Nullable
  public FairyVisit getVisit() {
    return this.visit;
  }

  public void setVisit(final FairyVisit visit) {
    this.visit = visit;
  }

  /**
   * A Glass Bottle catches a fairy that has finished growing its patch, the same way vanilla's
   * {@code Bucketable.bucketMobPickup} buckets an axolotl. A fairy still working is too busy.
   */
  @Override
  protected InteractionResult mobInteract(final Player player, final InteractionHand hand) {
    final ItemStack held = player.getItemInHand(hand);
    if (!held.is(Items.GLASS_BOTTLE) || this.caughtTicks > 0) {
      return super.mobInteract(player, hand);
    }
    // The client only predicts the arm swing; it doesn't know whether the fairy is done growing.
    if (!(this.level() instanceof ServerLevel level)) {
      return InteractionResult.SUCCESS;
    }
    if (!this.finishedGrowing) {
      player.displayClientMessage(
          Component.translatable("message.fertilegrounds.fairy_busy"), true);
      return InteractionResult.FAIL;
    }
    this.playSound(SoundEvents.BOTTLE_FILL, 1.0F, 1.5F);
    level.sendParticles(
        ParticleTypes.END_ROD, this.getX(), this.getY(), this.getZ(), 6, 0.15, 0.15, 0.15, 0.02);
    player.setItemInHand(
        hand, ItemUtils.createFilledResult(held, player, JarredFairyItem.caughtNow(level), false));
    if (player instanceof ServerPlayer serverPlayer) {
      ModCriteria.FAIRY_CAUGHT.trigger(serverPlayer);
    }
    this.caughtTicks = 1;
    return InteractionResult.SUCCESS;
  }

  /** Players can't hurt it (creative mode and /kill still can, so it never gets stuck). */
  @Override
  public boolean isInvulnerable() {
    return true;
  }

  /** Never written to disk: if its chunk unloads mid-visit, the fairy disappears. */
  @Override
  public boolean shouldBeSaved() {
    return false;
  }

  @Override
  public boolean isPushable() {
    return false;
  }
}
