package com.liasdan.supersentaicraft.items.sentai_40.shinkenger;

import com.google.common.collect.Lists;
import com.liasdan.supersentaicraft.effect.EffectCore;
import com.liasdan.supersentaicraft.items.sentai_40.ShinkengerItems;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.items.others.RangerFormChangeItem;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class SecretDiskItem extends RangerFormChangeItem {

	public SecretDiskItem(Properties properties, String formName, String riderName, String beltTex, MobEffectInstance... effects) {
		super(properties, formName, riderName, beltTex, effects);
	}

	@Override
	public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {

		ItemStack itemStack = player.getItemInHand(usedHand);

		ItemStack BELT = player.getItemBySlot(EquipmentSlot.FEET);

		if (!level.isClientSide() && !player.hasEffect(EffectCore.FORM_LOCK)) {
			if (BELT.getItem() instanceof RangerChangerItem belt) {
				if (shiftItem instanceof RangerFormChangeItem form && player.isShiftKeyDown()) {
					shiftItem.use(level, player, usedHand);
				} else if (canChange(player, belt, BELT)) {
					if (!player.isCreative()) {
						player.getCooldowns().addCooldown(this, 60);
						player.addEffect(new MobEffectInstance(EffectCore.FORM_LOCK, 20, 0, true, false));
					}
					int SLOT = slot;
					if (resetForm) {
						RangerChangerItem.resetFormItem(player.getItemBySlot(EquipmentSlot.FEET));
					}
					if (resetToMainForm & Objects.equals(belt.riderName, riderName)) {
						RangerChangerItem.resetFormItem(player.getItemBySlot(EquipmentSlot.FEET));
					}
					if (alsoChange1stSlot != null) {
						RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET), alsoChange1stSlot, 1);
					}
					if (alsoChange2ndSlot != null) {
						RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET), alsoChange2ndSlot, 2);
					}
					if (alsoChange3rdSlot != null) {
						RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET), alsoChange3rdSlot, 3);
					}
					if (alsoChange4thSlot != null) {
						RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET), alsoChange4thSlot, 4);
					}
					if (alsoUpdateOld != null) {
						RangerChangerItem.setOldFormItem(player.getItemBySlot(EquipmentSlot.FEET), alsoUpdateOld, SLOT);
					}
					if (setToArmorForm) {
						RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET), belt.armorFormItem, 1);
					}

					if (usedHand == InteractionHand.OFF_HAND & offhand) {
						SLOT = offhandSlot;
					}

					if (switchItem != null & RangerChangerItem.getFormItem(player.getItemBySlot(EquipmentSlot.FEET), SLOT) == this) {
						RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET), switchItem, SLOT);
					} else {
						RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET), this, SLOT);
					}
					if (alsoChange5thSlot != null) {
						RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET), alsoChange5thSlot, 5);
					}

					if (this == ShinkengerItems.HYPER_DISK.get())
					{
						if (belt==ShinkengerItems.SUSHI_CHANGER.get())
						{
							if (player.getItemBySlot(EquipmentSlot.OFFHAND).getItem()==ShinkengerItems.SAKANAMARU.get()) RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET),this, SLOT);
						}
						else
						{
							if (player.getItemBySlot(EquipmentSlot.OFFHAND).getItem()==ShinkengerItems.SHINKENMARU.get())	RangerChangerItem.setFormItem(player.getItemBySlot(EquipmentSlot.FEET),this, SLOT);
						}
					}

				} else if (!alternative.isEmpty()) {

					for (RangerFormChangeItem alternativeItem_form_change : alternative) {
						alternativeItem_form_change.use(level, player, usedHand);
					}
				}
			}
		}
		return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
	}
}