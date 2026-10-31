package com.liasdan.supersentaicraft.items.sentai_10.denziman;

import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.items.sentai_10.DenzimanItems;
import com.liasdan.supersentaicraft.items.sentai_10.SunVulcanItems;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredItem;

public class DenziRingItem extends RangerChangerItem{

	public DenziRingItem(Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item>torso, DeferredItem<Item> legs, Properties properties)
	{
		super(material, rider, baseFormItem, head, torso, legs, properties);
	}
	
	@Override
	public String getText(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity rider, String rangerName)
	{
		String belt = ((RangerChangerItem)itemstack.getItem()).beltText;
		
		boolean fly = !rider.onGround();
		
		if (equipmentSlot == EquipmentSlot.FEET) {
			if (!isTransformed(rider)) {
				return "blank";
			}
			else {
				if (rider.getMainHandItem().getItem() == DenzimanItems.RED_DENZI_STICK.get() |
						rider.getMainHandItem().getItem() == DenzimanItems.BLUE_DENZI_STICK.get() |
						rider.getMainHandItem().getItem() == DenzimanItems.YELLOW_DENZI_STICK.get() |
						rider.getMainHandItem().getItem() == DenzimanItems.GREEN_DENZI_STICK.get() |
						rider.getMainHandItem().getItem() == DenzimanItems.PINK_DENZI_STICK.get()) {
					belt = getFormItem(itemstack, 1).getBeltTex() + "_empty";
				} else if (((RangerChangerItem) itemstack.getItem()).beltText == null) {
					belt = getFormItem(itemstack, 1).getBeltTex();
				}
				return "belts/" + belt;
			}
		}
		else return rangerName+getFormItem(itemstack,1).getFormName(fly);
	}
}