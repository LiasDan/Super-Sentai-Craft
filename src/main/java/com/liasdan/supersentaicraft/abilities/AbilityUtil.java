package com.liasdan.supersentaicraft.abilities;

import com.liasdan.supersentaicraft.abilities.misc_abilities.MiscAbilities;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.items.others.RangerFormChangeItem;
import com.liasdan.supersentaicraft.network.payload.AnimPayload;
import com.liasdan.supersentaicraft.network.payload.EndAnimationPayload;
import com.liasdan.supersentaicraft.world.attribute.Attributes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.Comparator;

import static com.liasdan.supersentaicraft.items.others.RangerChangerItem.getFormItem;
import static com.liasdan.supersentaicraft.attachments.AttachmentTypes.*;

public class AbilityUtil {
    public static void calculateAbility(LivingEntity user, String ability) {
        if (!user.level().isClientSide() && user.getData(ABILITY_TICK) == 0 && user.getData(ABILITY_COOLDOWN) == 0 && !user.isSleeping()) {
            AttributeInstance abilityMeter = user.getAttribute(Attributes.ABILITY_METER);
            assert abilityMeter != null;
            boolean costMeter = (!(user instanceof Player player) || !player.isCreative()) && (!(user.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem driverItem) || !driverItem.isTransformed(user));
            switch (ability) {
                case "grow", "shrink", "gatling", "cannon":
                    if (costMeter && abilityMeter.getValue() >= 100) {
                        abilityMeter.setBaseValue(abilityMeter.getValue() - 100);
                        user.setData(USED_ABILITY, ability);
                    } else if (!costMeter) {
                        user.setData(USED_ABILITY, ability);
                    }
                    break;
                case "fish", "warp", "flight_boost":
                    if (costMeter && abilityMeter.getValue() >= 15) {
                        abilityMeter.setBaseValue(abilityMeter.getValue() - 15);
                        user.setData(USED_ABILITY, ability);
                    } else if (!costMeter) {
                        user.setData(USED_ABILITY, ability);
                    }
                    break;
            }
        }
    }


    public static void useAbility(LivingEntity user) {
        if (!user.level().isClientSide()) {
            switch (user.getData(USED_ABILITY).toLowerCase()) {
                case "flight_boost":
                    MiscAbilities.flightBoost(user);
                    break;
                case "grow":
                    MiscAbilities.grow(user);
                    break;
                case "gatling":
                    MiscAbilities.gatling(user);
                    break;
                case "cannon":
                    MiscAbilities.cannon(user);
                    break;
                case "fish":
                    MiscAbilities.fishAbility(user);
                    break;
                case "warp":
                    MiscAbilities.warp(user);
                    break;
            }
        }
    }

    public static ArrayList<String> getAbility(LivingEntity user, int abilitySlot) {
        ArrayList<String> returnedAbility = new ArrayList<String>();
        if (!user.level().isClientSide()) {
            ItemStack belt = null;

            if (user.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem && ((RangerChangerItem) user.getItemBySlot(EquipmentSlot.FEET).getItem()).isTransformed(user)) {
                belt = user.getItemBySlot(EquipmentSlot.FEET);
            }
            if (belt != null) {
                var beltCheck = ((RangerChangerItem) user.getItemBySlot(EquipmentSlot.FEET).getItem());
                switch (abilitySlot) {
                    case 1:
                        if (beltCheck.numBaseFormItems != 1) {
                            for (int n = 1; n <= beltCheck.numBaseFormItems; n++) {
                                if (getFormItem(belt, n) != null && getFormItem(belt, n) instanceof RangerFormChangeItem item && !item.getSlotOneAbility().isEmpty()) {

                                    String priority = Integer.toString(RangerChangerItem.getFormItem(belt, 1).getSlotOneAbilityPriotiy());
                                    returnedAbility.add(priority + getFormItem(belt, n).getSlotOneAbility());
                                }
                            }
                        } else {
                            String priority = Integer.toString(RangerChangerItem.getFormItem(belt, 1).getSlotOneAbilityPriotiy());
                            returnedAbility.add(priority + getFormItem(belt, 1).getSlotOneAbility());
                        }
                        break;
                    case 2:
                        if (beltCheck.numBaseFormItems != 1) {
                            for (int n = 1; n <= beltCheck.numBaseFormItems; n++) {
                                if (getFormItem(belt, n) != null && getFormItem(belt, n) instanceof RangerFormChangeItem item && !item.getSlotTwoAbility().isEmpty()) {
                                    String priority = Integer.toString(RangerChangerItem.getFormItem(belt, 1).getSlotTwoAbilityPriority());
                                    returnedAbility.add(priority + getFormItem(belt, n).getSlotTwoAbility());
                                }
                            }
                        } else {
                            String priority = Integer.toString(RangerChangerItem.getFormItem(belt, 1).getSlotTwoAbilityPriority());
                            returnedAbility.add(priority + getFormItem(belt, 1).getSlotTwoAbility());
                        }
                        break;
                }
                if (!returnedAbility.isEmpty()) {
                    returnedAbility.sort(Comparator.naturalOrder());
                }
                return returnedAbility;
            }
        }
        return returnedAbility;
    }

    public static void cancelAbility(LivingEntity user, String afterAnimation, int delayAnimationEndTicks) {
        if (!user.level().isClientSide()) {
            user.setData(USED_ABILITY, "");
            user.setData(ABILITY_TICK, 0);
            user.setInvulnerable(false);
            if (user instanceof Player) {
                if (!afterAnimation.isEmpty()) {
                    PacketDistributor.sendToAllPlayers(new AnimPayload(afterAnimation, "attack", true, user.getStringUUID()));
                    user.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 2, true, false));
                } else if (delayAnimationEndTicks == 0) {
                    PacketDistributor.sendToAllPlayers(new EndAnimationPayload(user.getStringUUID(), "attack", true));
                } else {
                    user.setData(DELAY_ANIMATION_END, true);
                    user.setData(DELAY_ANIMATION_END_TICKS, delayAnimationEndTicks);
                }
            }
        }
    }
}