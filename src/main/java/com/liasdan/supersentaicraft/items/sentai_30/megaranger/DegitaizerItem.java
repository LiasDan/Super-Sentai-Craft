package com.liasdan.supersentaicraft.items.sentai_30.megaranger;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.items.OtherItems;
import com.liasdan.supersentaicraft.items.others.RangerArmorItem;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import com.liasdan.supersentaicraft.items.sentai_30.GoGoVItems;
import com.liasdan.supersentaicraft.items.sentai_30.MegarangerItems;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

public class DegitaizerItem extends RangerChangerItem{

	public DegitaizerItem(Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item>torso, DeferredItem<Item> legs, Properties properties)
	{
		super(material, rider, baseFormItem, head, torso, legs, properties);
		hasBasicBeltInfo=false;
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {

		Item formItem = this.getFormItem(stack, 1);
		Item formItem2 = this.getFormItem(stack, 2);

		if (formItem2== OtherItems.BLANK_FORM.get()) tooltipComponents.add(Component.literal(Component.translatable(formItem.toString() + ".form").getString()));
		else {
			tooltipComponents.add(Component.literal(Component.translatable(formItem.toString() + ".form").getString()
					+ " " + Component.translatable(formItem2.toString() + ".form").getString()));
		}
		super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
	}
	
	@Override
	public String getText(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity rider, String riderName)
	{
		String belt = ((RangerChangerItem)itemstack.getItem()).beltText;
		
		boolean fly = !rider.onGround();
		
		if (equipmentSlot == EquipmentSlot.FEET) {
			if (!isTransformed(rider)) {
				return "belts/degitaizer";
			}
			else {
				if (rider.getMainHandItem().getItem() == MegarangerItems.MEGA_SHOT.get() |
						rider.getMainHandItem().getItem() == MegarangerItems.MEGA_MAGNUM.get() |
						rider.getMainHandItem().getItem() == MegarangerItems.MEGA_SNIPER.get() |
						rider.getMainHandItem().getItem() == MegarangerItems.DRILL_SNIPER.get() |
						rider.getMainHandItem().getItem() == MegarangerItems.DRILL_SNIPER_CUSTOM.get() |
						rider.getMainHandItem().getItem() == MegarangerItems.ROD_SNIPER.get() |
						rider.getMainHandItem().getItem() == MegarangerItems.TOMAHAWK_SNIPER.get() |
						rider.getMainHandItem().getItem() == MegarangerItems.SLING_SNIPER.get() |
						rider.getMainHandItem().getItem() == MegarangerItems.CAPTURE_SNIPER.get()) {
					belt = getFormItem(itemstack, 1).getBeltTex() + "_empty";
				} else if (((RangerChangerItem) itemstack.getItem()).beltText == null) {
					belt = getFormItem(itemstack, 1).getBeltTex();
				}
				return "belts/" + belt;
			}
		}
		else if (equipmentSlot == EquipmentSlot.HEAD) {
			if (getFormItem(itemstack,2).getFormName(fly)=="") return "blank";
			else return getFormItem(itemstack,2).getFormName(fly);
		}
		else return riderName+getFormItem(itemstack,1).getFormName(fly);
	}

	@Override
	public ResourceLocation getBeltModelResource(ItemStack itemstack, RangerArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
		if (!isTransformed(rider)) return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "geo/left_brace.geo.json");
		return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, getFormItem(itemstack, 1).getBeltModel());
	}

	public  boolean getPartsForSlot(ItemStack itemBySlot, EquipmentSlot currentSlot, String  part) {

		switch (currentSlot) {
			case HEAD ->{
				if (part =="head") return true;
				if (part =="body") return true;
				if (part =="rightArm") return true;
				if (part =="leftArm") return true;
				if (part =="rightLeg") return true;
				if (part =="leftLeg") return true;
			}
			case CHEST -> {
				if (part =="head") return true;
				if (part =="body") return true;
				if (part =="rightArm") return true;
				if (part =="leftArm") return true;
			}
			case LEGS -> {
				if (part =="rightLeg") return true;
				if (part =="leftLeg") return true;
			}
			default -> {}
		}
		return false;
	}
}