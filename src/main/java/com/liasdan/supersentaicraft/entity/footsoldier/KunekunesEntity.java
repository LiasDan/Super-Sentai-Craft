package com.liasdan.supersentaicraft.entity.footsoldier;

import com.liasdan.supersentaicraft.entity.MobsCore;
import com.liasdan.supersentaicraft.items.MobsItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class KunekunesEntity extends BaseFootsoldierEntity {

    public KunekunesEntity(EntityType<? extends BaseFootsoldierEntity> type, Level level) {
        super(type, level);
        NAME="kunekune";
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(MobsItems.KUNEKUNES_SWORD.get()));
    }

    public void remove(RemovalReason p_149847_) {
    	if ( this.isDeadOrDying()) {
    		if (this.random.nextInt(5) == 1) {
				BaseFootsoldierEntity boss = MobsCore.NEZIRANGER.get().create(this.level());
				if (boss != null) {
					boss.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
					this.level().addFreshEntity(boss);
				}
			}
		}
		super.remove(p_149847_);
	}
}