package com.liasdan.supersentaicraft.items.sentai_50.boonboomger;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.items.others.RangerArmorItem;
import com.liasdan.supersentaicraft.items.sentai_50.BoonboomgerItems;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

public class BoonboomChangerItem extends RangerChangerItem{

	public BoonboomChangerItem(Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item>torso, DeferredItem<Item> legs, Properties properties)
	{
		super(material, rider, baseFormItem, head, torso, legs, properties);
		hasBasicBeltInfo=false;
	}

	@Override
	public String getText(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity rider, String riderName)
	{
		boolean fly = rider instanceof Player player && player.getAbilities().flying;

		if (equipmentSlot == EquipmentSlot.FEET) {
			String belt = ((RangerChangerItem)itemstack.getItem()).beltText;
			if (!isTransformed(rider)) {
				if (getFormItem(itemstack, 1).getBeltTex()=="boonboomger_belt") belt = "boonboom_changer";
				else belt = "blank";
			}
			else {
				if (((RangerChangerItem)itemstack.getItem()).beltText==null) {
					belt = getFormItem(itemstack,1).getBeltTex();
				}
			}
			return "belts/"+belt;
		}
		else return getFormItem(itemstack,1).getRiderName(riderName)+getFormItem(itemstack,1).getFormName(fly);
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {

		Item formItem = this.getFormItem(stack, 1);

		if (formItem== BoonboomgerItems.CHAMPION_CHANGER.get()) {
			if (this == BoonboomgerItems.RED_BOONBOOM_CHANGER.get()) tooltipComponents.add(Component.translatable("supersentaicraft:champion_bun_red.form"));
			if (this == BoonboomgerItems.BLUE_BOONBOOM_CHANGER.get()) tooltipComponents.add(Component.translatable("supersentaicraft:champion_bun_blue.form"));
			if (this == BoonboomgerItems.PINK_BOONBOOM_CHANGER.get()) tooltipComponents.add(Component.translatable("supersentaicraft:champion_bun_pink.form"));
		}
		else if (formItem== BoonboomgerItems.CHAMPION_CHANGER_2.get()) {
			if (this == BoonboomgerItems.BLACK_BOONBOOM_BOOSTER.get()) tooltipComponents.add(Component.translatable("supersentaicraft:champion_bun_black.form"));
			if (this == BoonboomgerItems.ORANGE_BOONBOOM_BOOSTER.get()) tooltipComponents.add(Component.translatable("supersentaicraft:champion_bun_orange.form"));
		}
		else {
			tooltipComponents.add(Component.translatable(formItem.toString() + ".form"));
		}
		super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
	}

	@Override
	public ResourceLocation getBeltModelResource(ItemStack itemstack, RangerArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
		if (!isTransformed(rider)) return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "geo/left_brace.geo.json");
		return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, getFormItem(itemstack, 1).getBeltModel());
	}
}