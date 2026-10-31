package com.liasdan.supersentaicraft.abilities;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.items.others.RangerFormChangeItem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

import java.util.ArrayList;
import java.util.Comparator;

import static com.liasdan.supersentaicraft.SuperSentaiCraftCore.MODID;
import static com.liasdan.supersentaicraft.items.others.RangerChangerItem.getFormItem;

@Mod(value = MODID, dist = Dist.CLIENT)
public class ClientAbilityUtil {
    public static ArrayList<String> clientGetAbility(int abilitySlot) {
        ArrayList<String> returnedAbility = new ArrayList<String>();
        ItemStack belt = null;
        Player user = Minecraft.getInstance().player;

        if (user.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem && ((RangerChangerItem) user.getItemBySlot(EquipmentSlot.FEET).getItem()).isTransformed(user)) {
            belt = user.getItemBySlot(EquipmentSlot.FEET);
        }
        if (belt != null) {
            var beltCheck = ((RangerChangerItem) user.getItemBySlot(EquipmentSlot.FEET).getItem());
            switch (abilitySlot) {
                case 2:
                    if (beltCheck.numBaseFormItems != 1) {
                        for (int n = 1; n <= beltCheck.numBaseFormItems; n++) {
                            if (getFormItem(belt, n) != null && getFormItem(belt, n) instanceof RangerFormChangeItem item && !item.getSlotOneAbility().isEmpty()) {
                                String priority = Integer.toString(getFormItem(belt, 1).getSlotOneAbilityPriotiy());
                                returnedAbility.add(priority + getFormItem(belt, n).getSlotOneAbility());
                            }
                        }
                    } else {
                        String priority = Integer.toString(getFormItem(belt, 1).getSlotOneAbilityPriotiy());
                        returnedAbility.add(priority + getFormItem(belt, 1).getSlotOneAbility());
                    }
                    break;
                case 1:
                    if (beltCheck.numBaseFormItems != 1) {
                        for (int n = 1; n <= beltCheck.numBaseFormItems; n++) {
                            if (getFormItem(belt, n) != null && getFormItem(belt, n) instanceof RangerFormChangeItem item && !item.getSlotTwoAbility().isEmpty()) {
                                String priority = Integer.toString(getFormItem(belt, 1).getSlotTwoAbilityPriority());
                                returnedAbility.add(priority + getFormItem(belt, n).getSlotTwoAbility());
                            }
                        }
                    } else {
                        String priority = Integer.toString(getFormItem(belt, 1).getSlotTwoAbilityPriority());
                        returnedAbility.add(priority + getFormItem(belt, 1).getSlotTwoAbility());
                    }
                    break;
            }
            if (!returnedAbility.isEmpty()) {
                returnedAbility.sort(Comparator.naturalOrder());
            }
            return returnedAbility;
        }
        return returnedAbility;
    }

    public static ResourceLocation returnAbilityIcon(String returnedAbility) {
        return switch (returnedAbility) {
            case "flight_boost" -> ResourceLocation.fromNamespaceAndPath(MODID, "textures/mob_effect/glide.png");
            case "grow" -> ResourceLocation.fromNamespaceAndPath(MODID, "textures/mob_effect/big.png");
            case "gatling" -> ResourceLocation.fromNamespaceAndPath(MODID, "textures/mob_effect/gatling.png");
            case "cannon" -> ResourceLocation.fromNamespaceAndPath(MODID, "textures/mob_effect/cannon.png");
            case "fish" -> ResourceLocation.fromNamespaceAndPath(MODID, "textures/mob_effect/fish.png");
            case "warp" -> ResourceLocation.fromNamespaceAndPath(MODID, "textures/mob_effect/warp.png");
            default -> null;
        };
    }
}


