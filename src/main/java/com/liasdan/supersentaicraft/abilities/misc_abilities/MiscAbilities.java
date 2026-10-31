package com.liasdan.supersentaicraft.abilities.misc_abilities;

import com.liasdan.supersentaicraft.abilities.AbilityUtil;
import com.liasdan.supersentaicraft.effect.EffectCore;
import com.liasdan.supersentaicraft.entity.projectile.BaseProjectileEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import static com.liasdan.supersentaicraft.items.others.RangerChangerItem.getFormItem;
import static com.liasdan.supersentaicraft.attachments.AttachmentTypes.ABILITY_COOLDOWN;
import static com.liasdan.supersentaicraft.attachments.AttachmentTypes.ABILITY_TICK;

public class MiscAbilities {
    private static String[] effects;

    public static void flightBoost(LivingEntity user) {
        if (!user.level().isClientSide()) {
            user.setData(ABILITY_COOLDOWN, 40);
            user.setData(ABILITY_TICK, 1);
            if (!user.isFallFlying() && user instanceof Player player) {
                user.teleportTo(user.getX(), user.getY() + 2, user.getZ());
                user.jumpFromGround();
                player.startFallFlying();
            }
            user.setDeltaMovement(user.getDeltaMovement().add(user.getLookAngle().scale(1.75)));
            user.hurtMarked = true;
            AbilityUtil.cancelAbility(user, "", 0);
        }
    }

    public static void gatling(LivingEntity user) {
        if (!user.level().isClientSide()) {
            user.setData(ABILITY_COOLDOWN, 150);
            if (user.getData(ABILITY_TICK) <= 50) {
                BaseProjectileEntity baseProjectile = new BaseProjectileEntity(user.level(), user, "laser", 8, 0, effects);
                baseProjectile.setTexture("yellow_laser");
                baseProjectile.setModel("short_laser");
                baseProjectile.setGlowing(true);
                baseProjectile.shootFromRotation(user, user.getXRot(), user.getYRot(), 0.0F, 2f, 3F);
                user.level().addFreshEntity(baseProjectile);
            }
            if (user.getData(ABILITY_TICK) >= 50) {
                AbilityUtil.cancelAbility(user, "", 0);
                return;
            }
            user.setData(ABILITY_TICK, user.getData(ABILITY_TICK) + 1);
        }
    }

    public static void cannon(LivingEntity user) {
        if (!user.level().isClientSide()) {
            user.setData(ABILITY_COOLDOWN, 150);
            BaseProjectileEntity baseProjectile = new BaseProjectileEntity(user.level(), user, "rocket", 8, 2, effects);
            baseProjectile.setTexture("rocket");
            baseProjectile.setModel("rocket");
            baseProjectile.setGlowing(false);
            baseProjectile.shootFromRotation(user, user.getXRot(), user.getYRot(), 0.0F, 2f, 1F);
            user.level().addFreshEntity(baseProjectile);
            AbilityUtil.cancelAbility(user, "", 0);
        }
    }

    public static void fishAbility(LivingEntity user) {
        if (!user.level().isClientSide() && user instanceof Player player) {
            user.setData(ABILITY_COOLDOWN, 100);
            Item fish = Items.SALMON;
            if (user.isOnFire()) {
                fish = Items.COOKED_SALMON;
            }
            player.drop(new ItemStack(fish, 1), false);
            AbilityUtil.cancelAbility(user, "", 0);
        }
    }

    public static void warp(LivingEntity user) {
        if (!user.level().isClientSide() && user instanceof Player player) {
            user.setData(ABILITY_COOLDOWN, 150);
            ThrownEnderpearl pearl = new ThrownEnderpearl(player.level(), player);
            pearl.setPos(pearl.getX(), player.getY(0.5D) + 0.5D, pearl.getZ());
            pearl.addDeltaMovement(player.getLookAngle().scale(3));
            player.level().addFreshEntity(pearl);
            AbilityUtil.cancelAbility(user, "", 0);
        }

    }

    public static void grow(LivingEntity user) {
        if (!user.level().isClientSide()) {
            user.setData(ABILITY_COOLDOWN, 50);
            if (user.getData(ABILITY_TICK) == 0) {
                user.addEffect(new MobEffectInstance(EffectCore.BIG, 300, 2, true, false));
            }
            if (user.getData(ABILITY_TICK) >= 50) {
                AbilityUtil.cancelAbility(user, "", 0);
            }
            user.setData(ABILITY_TICK, user.getData(ABILITY_TICK) + 1);
        }
    }
}