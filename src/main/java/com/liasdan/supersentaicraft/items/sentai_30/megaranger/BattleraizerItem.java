package com.liasdan.supersentaicraft.items.sentai_30.megaranger;

import com.liasdan.supersentaicraft.effect.EffectCore;
import com.liasdan.supersentaicraft.items.others.BaseItem;
import com.liasdan.supersentaicraft.items.sentai_30.gogo_v.GoGoBraceItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BattleraizerItem extends BaseItem {

    public BattleraizerItem(Properties prop) {
        super(prop);
    }

    public void inventoryTick(ItemStack p_41404_, Level p_41405_, Entity p_41406_, int p_41407_, boolean p_41408_) {

        if (p_41406_ instanceof Player player) {
            if (player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof DegitaizerItem belt && belt.isTransformed(player)) {
                ItemStack Belt = player.getItemBySlot(EquipmentSlot.FEET);

                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST,40,4,true,false));
            }
        }
    }
}