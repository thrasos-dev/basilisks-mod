package net.pixeldreamstudios.mobs_of_mythology.basilisks.entity;

import mod.azure.azurelib.common.api.common.animatable.GeoEntity;
import mod.azure.azurelib.core.animatable.instance.AnimatableInstanceCache;
import mod.azure.azurelib.core.animatable.instance.SingletonAnimatableInstanceCache;
import mod.azure.azurelib.core.animation.AnimatableManager;
import mod.azure.azurelib.core.animation.Animation;
import mod.azure.azurelib.core.animation.AnimationController;
import mod.azure.azurelib.core.animation.RawAnimation;
import mod.azure.azurelib.core.object.PlayState;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.pixeldreamstudios.mobs_of_mythology.basilisks.MythBasilisks;
import org.jetbrains.annotations.Nullable;

public class BasiliskEntity extends AbstractChestedHorse implements GeoEntity {
    private final AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache(this);

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("walk");
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("run");
    private static final RawAnimation ATTACK = RawAnimation.begin().then("attack", Animation.LoopType.PLAY_ONCE);
    private static final RawAnimation IDLE_RIDING = RawAnimation.begin().thenLoop("idle_riding");
    private static final RawAnimation WALK_RIDING = RawAnimation.begin().thenLoop("walk_riding");
    private static final RawAnimation RUN_RIDING = RawAnimation.begin().thenLoop("run_riding");

    public BasiliskEntity(EntityType<? extends AbstractChestedHorse> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMobAttributes()
                .add(Attributes.MAX_HEALTH, MythBasilisks.config.basiliskHealth)
                .add(Attributes.ATTACK_DAMAGE, MythBasilisks.config.basiliskAttackDamage)
                .add(Attributes.ATTACK_KNOCKBACK, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.2f)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75)
                .add(Attributes.JUMP_STRENGTH, 0.5f);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.5, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Mob.class, 5, false, false,
                target -> target instanceof Monster && !(target instanceof Creeper)
                        && target.isAlive()
                        && !(target instanceof Player player && player.getAbilities().invulnerable)
                        && !isAlliedTo(target)));
    }

    @Override
    protected void randomizeAttributes(RandomSource randomSource) {
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(ItemTags.MEAT);
    }

    @Override
    protected boolean handleEating(Player player, ItemStack itemStack) {
        boolean bl = false;
        float f = 0.0F;
        if (itemStack.is(ItemTags.MEAT)) {
            f = 4.0F;
        }

        if (this.getHealth() < this.getMaxHealth() && f > 0.0F) {
            this.heal(f);
            bl = true;
        }

        if (bl) {
            this.eat();
            this.gameEvent(GameEvent.EAT);
        }

        return bl;
    }

    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity entity, EntityDimensions entityDimensions, float f) {
        return super.getPassengerAttachmentPoint(entity, entityDimensions, f)
                .add(new Vec3(0.0, 0.01 * (double) f, -0.1 * (double) f)
                        .yRot(-this.getYRot() * (float) (Math.PI / 180.0)));
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        boolean result = super.doHurtTarget(target);
        if (result) {
            this.triggerAnim("attackController", "attack");
        }
        return result;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar
                .add(new AnimationController<>(this, "controller", 3, state -> {
                    if (isSaddled() || (!isSaddled() && hasExactlyOnePlayerPassenger())) {
                        if (state.isMoving() && !swinging) {
                            if (isAggressive() || hasExactlyOnePlayerPassenger()) {
                                state.getController().setAnimation(RUN_RIDING);
                                return PlayState.CONTINUE;
                            }
                            state.getController().setAnimation(WALK_RIDING);
                            return PlayState.CONTINUE;
                        }
                        state.getController().setAnimation(IDLE_RIDING);
                        return PlayState.CONTINUE;
                    }
                    if (state.isMoving() && !swinging) {
                        if (isAggressive() || hasExactlyOnePlayerPassenger()) {
                            state.getController().setAnimation(RUN);
                            return PlayState.CONTINUE;
                        }
                        state.getController().setAnimation(WALK);
                        return PlayState.CONTINUE;
                    }
                    state.getController().setAnimation(IDLE);
                    return PlayState.CONTINUE;
                }))
                .add(new AnimationController<>(this, "attackController", 3, event -> {
                    swinging = false;
                    return PlayState.STOP;
                }).triggerableAnim("attack", ATTACK));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    private void eat() {
        if (!this.isSilent()) {
            SoundEvent soundEvent = this.getEatingSound();
            if (soundEvent != null) {
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                        soundEvent, this.getSoundSource(), 1.0F,
                        1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F);
            }
        }
    }

    @Override
    public boolean causeFallDamage(float f, float g, DamageSource damageSource) {
        if (f > 1.0F) {
            this.playSound(SoundEvents.HORSE_LAND, 0.4F, 1.0F);
        }

        int i = this.calculateFallDamage(f, g);
        if (i <= 0) {
            return false;
        } else {
            this.hurt(damageSource, (float) i);
            if (this.isVehicle()) {
                for (Entity entity : this.getIndirectPassengers()) {
                    entity.hurt(damageSource, (float) i);
                }
            }
            this.playBlockFallSound();
            return true;
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        this.playSound(SoundEvents.SNIFFER_IDLE, 1.0f, 0.25f);
        return null;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        this.playSound(SoundEvents.SNIFFER_HURT, 1.0f, 0.25f);
        return null;
    }

    @Override
    protected SoundEvent getDeathSound() {
        this.playSound(SoundEvents.SNIFFER_DEATH, 1.0f, 0.25f);
        return null;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.SNIFFER_STEP, 0.25f, 0.75f);
    }

    @Override
    protected void playJumpSound() {
        this.playSound(SoundEvents.GOAT_SCREAMING_LONG_JUMP, 0.4F, 0.5F);
    }

    @Nullable
    protected SoundEvent getEatingSound() {
        this.playSound(SoundEvents.SNIFFER_EAT, 1.0f, 0.5f);
        return null;
    }
}
