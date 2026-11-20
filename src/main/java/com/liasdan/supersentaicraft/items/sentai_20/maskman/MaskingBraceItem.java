package com.liasdan.supersentaicraft.items.sentai_20.maskman;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.items.OtherItems;
import com.liasdan.supersentaicraft.items.others.RangerArmorItem;
import com.liasdan.supersentaicraft.items.sentai_20.MaskmanItems;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredItem;

import javax.print.attribute.standard.MediaSize;

public class MaskingBraceItem extends RangerChangerItem{

	public MaskingBraceItem (Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item>torso, DeferredItem<Item> legs, Properties properties)
	{
		super(material, rider, baseFormItem, head, torso, legs, properties);
	}
	
	@Override
	public String getText(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity rider, String riderName)
	{
		double henshin_tick = getHenshinTick(itemstack, rider);
		String belt = ((RangerChangerItem)itemstack.getItem()).beltText;
		
		boolean fly = !rider.onGround();
		
		if (equipmentSlot == EquipmentSlot.FEET) {
			if (!isTransformed(rider) || henshin_tick > baseFormItem.getFormDelay()) {
				return "belts/masking_brace";
			}
			else {
				if (rider.getMainHandItem().getItem() == MaskmanItems.LASER_MAGNUM.get()) {
					belt = getFormItem(itemstack, 1).getBeltTex() + "_empty";
				} else if (((RangerChangerItem) itemstack.getItem()).beltText == null) {
					belt = getFormItem(itemstack, 1).getBeltTex();
				}
				return "belts/" + belt;
			}
		}
		else return getFormItem(itemstack, 1, henshin_tick).getRiderName(riderName) + getFormItem(itemstack, 1, henshin_tick).getFormName(fly);
	}

	@Override
	public ResourceLocation getBeltModelResource(ItemStack itemstack, RangerArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
		double henshin_tick = getHenshinTick(itemstack, rider);
		if (!isTransformed(rider) || henshin_tick > baseFormItem.getFormDelay()) return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "geo/left_brace.geo.json");
		return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, getFormItem(itemstack, 1).getBeltModel());
	}
}