package com.liasdan.supersentaicraft.items.client;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.items.others.RangerArmorItem;
import com.liasdan.supersentaicraft.items.others.RangerChangerItem;

import com.liasdan.supersentaicraft.world.attribute.Attributes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animation.AnimationProcessor;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;

import static com.liasdan.supersentaicraft.world.attribute.Attributes.WINGS_OUT;

public class RangerArmorModel<T extends RangerArmorItem> extends GeoModel<T> {

	public RangerArmorModel() {
	}

	@Override
	public ResourceLocation getModelResource(T animatable, @Nullable GeoRenderer<T> renderer) {
		if (renderer instanceof RangerArmorRenderer riderRenderer) {
			LivingEntity rider = riderRenderer.GetEntity();
			EquipmentSlot slot = riderRenderer.getCurrentSlot();

			if (rider.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem riderDriverItem) {
				if (slot == EquipmentSlot.FEET) {
					return riderDriverItem.getBeltModelResource(rider.getItemBySlot(EquipmentSlot.FEET), animatable, slot, rider);
				} else {
					if (riderDriverItem.isTransformed(rider))
						return riderDriverItem.getModelResource(rider.getItemBySlot(EquipmentSlot.FEET), animatable, slot, rider);
				}
			}
		}
		return getModelResource(animatable);
	}

	@Override
	public ResourceLocation getModelResource(RangerArmorItem animatable) {
		return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "geo/ranger.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(T animatable, @Nullable GeoRenderer<T> renderer) {
		if (renderer instanceof RangerArmorRenderer riderRenderer) {
			LivingEntity RIDER = riderRenderer.GetEntity();
			EquipmentSlot slot = riderRenderer.getCurrentSlot();
			ItemStack BELT = RIDER.getItemBySlot(EquipmentSlot.FEET);
			if (BELT.getItem() instanceof RangerChangerItem DRIVER && (slot == EquipmentSlot.FEET || DRIVER.isTransformed(RIDER))) {
				return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "textures/armor/" + DRIVER.getText(BELT, slot, RIDER, DRIVER.riderName) + ".png");
			}
		}
		return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "textures/armor/blank.png");
	}

	@Override
	public ResourceLocation getTextureResource(RangerArmorItem animatable) {
		return ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "textures/armor/blank.png");
	}


	@Override
	public ResourceLocation getAnimationResource(RangerArmorItem animatable) {
		return  ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "animations/ranger.animation.json");
	}

	@Override
	public void setCustomAnimations(T an, long instanceId, AnimationState<T> state) {

		Entity entity = state.getData(DataTickets.ENTITY);
		if (entity instanceof LivingEntity RIDER) {
			double GetTransforming = RIDER.getAttribute(Attributes.IS_TRANSFORMING).getBaseValue();
			double GetBallOld = RIDER.getAttribute(Attributes.BALL_ROT_OLD).getBaseValue();
			double GetBall = RIDER.getAttribute(Attributes.BALL_ROT).getBaseValue();
			double GetCapeOld = RIDER.getAttribute(Attributes.CAPE_ROT_OLD).getBaseValue();
			double GetCape = RIDER.getAttribute(Attributes.CAPE_ROT).getBaseValue();

			float Transforming = (float) Mth.lerp(1, GetTransforming, (GetTransforming - 1) - state.getPartialTick());
			float ball = (float) Mth.lerp(state.getPartialTick(), GetBallOld, GetBall);
			float Cape = (float) Mth.lerp(state.getPartialTick(), GetCapeOld, GetCape);

			GeoBone cape = this.getAnimationProcessor().getBone("cape");
			GeoBone cape2 = this.getAnimationProcessor().getBone("cape2");

			if (cape != null & Cape < 0) {
				cape.setRotX(Cape);
			}
			if (cape != null & ball != 0) {
				cape.setRotY(ball);
			}

			if (cape2 != null & Cape < 0) {
				cape2.setRotX(Cape);
			}
			if (cape2 != null & ball != 0) {
				cape2.setRotY(ball);
			}

			if (RIDER.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof RangerChangerItem belt) {
				belt.setCustomAnimations(an, instanceId, (AnimationState<RangerArmorItem>) state, (AnimationProcessor<RangerArmorItem>) getAnimationProcessor());

				GeoBone gozyuger_logo = this.getAnimationProcessor().getBone("gozyuger_logo");
				if (gozyuger_logo != null) {
					if (RangerChangerItem.isTransforming(RIDER)) {
						float size = Transforming/40;
						gozyuger_logo.setScaleX(1-size);
						gozyuger_logo.setScaleY(1-size);
						gozyuger_logo.setScaleZ(1f);

						gozyuger_logo.setHidden(false);
					}
					else {
						gozyuger_logo.setHidden(true);
					}
				}

				GeoBone WingsOut = getAnimationProcessor().getBone("WingsOut");
				GeoBone WingsOutRemove = getAnimationProcessor().getBone("WingsOutRemove");

				boolean areWingsOut = RIDER.getAttribute(WINGS_OUT).getValue() == 1;

				if (WingsOut != null) {
					WingsOut.setHidden(!areWingsOut);
				}
				if (WingsOutRemove != null) {
					WingsOutRemove.setHidden(areWingsOut);
				}
			}
		}
	}
}