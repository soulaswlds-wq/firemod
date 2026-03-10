package com.firemod.entity;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import java.util.List;

public class FireSpiritEntity extends PathfinderMob {

    private static final double BUFF_RADIUS = 8.0;
    private static final int BUFF_INTERVAL = 40;

    public FireSpiritEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setNoGravity(true);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(2, new RandomLookAroundGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 20.0)
            .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.tickCount % BUFF_INTERVAL == 0) {
            giveBuffToNearbyPlayers();
        }
        if (!this.level().isClientSide) {
            this.setDeltaMovement(
                this.getDeltaMovement().x,
                0.03,
                this.getDeltaMovement().z
            );
        }
    }

    private void giveBuffToNearbyPlayers() {
        List<Player> players = this.level().getEntitiesOfClass(
            Player.class,
            this.getBoundingBox().inflate(BUFF_RADIUS)
        );
        for (Player player : players) {
            player.addEffect(new MobEffectInstance(
                MobEffects.FIRE_RESISTANCE, 100, 0, false, true
            ));
        }
    }

    @Override
    public boolean fireImmune() {
        return true;
    }
}
