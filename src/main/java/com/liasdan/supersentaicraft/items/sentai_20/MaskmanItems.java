package com.liasdan.supersentaicraft.items.sentai_20;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.items.RangerTabs;
import com.liasdan.supersentaicraft.items.sentai_20.maskman.MaskingBraceItem;
import com.liasdan.supersentaicraft.items.others.*;

import com.liasdan.supersentaicraft.particle.ModParticles;
import com.liasdan.supersentaicraft.util.AnimationUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MaskmanItems {

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SuperSentaiCraftCore.MODID);
    
	public static final DeferredItem<Item> MASKMAN_LOGO = ITEMS.register("maskman_logo",
    		() -> new BaseItem(new Item.Properties()).AddToTabList(RangerTabs.MASKMAN));

	public static final DeferredItem<Item> RED_AURA_POWER = ITEMS.register("red_aura_power",
            () -> new RangerFormChangeItem(new Item.Properties(),"","red_mask","maskman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "maskman.henshin");
					}
					if (tick == 15d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
						LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
						thunder.setVisualOnly(true);
						thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
						player.level().addFreshEntity(thunder);
						((ServerLevel) player.level()).sendParticles(ParticleTypes.LAVA,
								player.getX(), player.getY() + 1,
								player.getZ(), 100, 0, 0, 0, 0.1);
					}}
			}.setFormDelay(15).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.MASKMAN));

	public static final DeferredItem<Item> BLACK_AURA_POWER = ITEMS.register("black_aura_power",
            () -> new RangerFormChangeItem(new Item.Properties(),"","black_mask","maskman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "maskman.henshin");
					}
					if (tick == 15d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.BLACK_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
						LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
						thunder.setVisualOnly(true);
						thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
						player.level().addFreshEntity(thunder);
						((ServerLevel) player.level()).sendParticles(ParticleTypes.LAVA,
								player.getX(), player.getY() + 1,
								player.getZ(), 100, 0, 0, 0, 0.1);
					}}
			}.setFormDelay(15).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.MASKMAN));

	public static final DeferredItem<Item> BLUE_AURA_POWER = ITEMS.register("blue_aura_power",
            () -> new RangerFormChangeItem(new Item.Properties(),"","blue_mask","maskman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "maskman.henshin");
					}
					if (tick == 15d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
						LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
						thunder.setVisualOnly(true);
						thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
						player.level().addFreshEntity(thunder);
						((ServerLevel) player.level()).sendParticles(ParticleTypes.LAVA,
								player.getX(), player.getY() + 1,
								player.getZ(), 100, 0, 0, 0, 0.1);
					}}
			}.setFormDelay(15).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.MASKMAN));

	public static final DeferredItem<Item> YELLOW_AURA_POWER = ITEMS.register("yellow_aura_power",
            () -> new RangerFormChangeItem(new Item.Properties(),"","yellow_mask","maskman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "maskman.henshin");
					}
					if (tick == 15d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
						LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
						thunder.setVisualOnly(true);
						thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
						player.level().addFreshEntity(thunder);
						((ServerLevel) player.level()).sendParticles(ParticleTypes.LAVA,
								player.getX(), player.getY() + 1,
								player.getZ(), 100, 0, 0, 0, 0.1);
					}}
			}.setFormDelay(15).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.MASKMAN));

	public static final DeferredItem<Item> PINK_AURA_POWER = ITEMS.register("pink_aura_power",
            () -> new RangerFormChangeItem(new Item.Properties(),"","pink_mask","maskman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "maskman.henshin");
					}
					if (tick == 15d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
						LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
						thunder.setVisualOnly(true);
						thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
						player.level().addFreshEntity(thunder);
						((ServerLevel) player.level()).sendParticles(ParticleTypes.LAVA,
								player.getX(), player.getY() + 1,
								player.getZ(), 100, 0, 0, 0, 0.1);
					}}
			}.setFormDelay(15).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.MASKMAN));
    
	public static final DeferredItem<Item> X1_AURA_POWER = ITEMS.register("x1_aura_power",
            () -> new RangerFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON),"","x1_mask","x1_mask_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "x1_mask.henshin");
					}
					if (tick == 15d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
						LightningBolt thunder = new LightningBolt(EntityType.LIGHTNING_BOLT, player.level());
						thunder.setVisualOnly(true);
						thunder.setPos(player.getX(), -1 + player.getY(), player.getZ());
						player.level().addFreshEntity(thunder);
						((ServerLevel) player.level()).sendParticles(ParticleTypes.LAVA,
								player.getX(), player.getY() + 1,
								player.getZ(), 100, 0, 0, 0, 0.1);
					}}
			}.setFormDelay(15).AddToTabList(RangerTabs.MASKMAN));
    
    public static final DeferredItem<Item> MASKMAN_HELMET = ITEMS.register("maskman_head",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<Item> MASKMAN_CHESTPLATE = ITEMS.register("maskman_torso",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<Item> MASKMAN_LEGGINGS = ITEMS.register("maskman_legs",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    
    public static final DeferredItem<Item> RED_MASKING_BRACE = ITEMS.register("red_masking_brace",
    		() -> new MaskingBraceItem(ArmorMaterials.DIAMOND,"red_mask",RED_AURA_POWER,MASKMAN_HELMET,MASKMAN_CHESTPLATE,MASKMAN_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<Item> BLACK_MASKING_BRACE = ITEMS.register("black_masking_brace",
    		() -> new MaskingBraceItem(ArmorMaterials.DIAMOND,"black_mask",BLACK_AURA_POWER,MASKMAN_HELMET,MASKMAN_CHESTPLATE,MASKMAN_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<Item> BLUE_MASKING_BRACE = ITEMS.register("blue_masking_brace",
    		() -> new MaskingBraceItem(ArmorMaterials.DIAMOND,"blue_mask",BLUE_AURA_POWER,MASKMAN_HELMET,MASKMAN_CHESTPLATE,MASKMAN_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<Item> YELLOW_MASKING_BRACE = ITEMS.register("yellow_masking_brace",
    		() -> new MaskingBraceItem(ArmorMaterials.DIAMOND,"yellow_mask",YELLOW_AURA_POWER,MASKMAN_HELMET,MASKMAN_CHESTPLATE,MASKMAN_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<Item> PINK_MASKING_BRACE = ITEMS.register("pink_masking_brace",
    		() -> new MaskingBraceItem(ArmorMaterials.DIAMOND,"pink_mask",PINK_AURA_POWER,MASKMAN_HELMET,MASKMAN_CHESTPLATE,MASKMAN_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<Item> X1_MASKING_BRACE = ITEMS.register("x1_masking_brace",
    		() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"x1_mask",X1_AURA_POWER,MASKMAN_HELMET,MASKMAN_CHESTPLATE,MASKMAN_LEGGINGS,new Item.Properties().rarity(Rarity.UNCOMMON)).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    
    public static final DeferredItem<BaseBlasterItem> LASER_MAGNUM = ITEMS.register("laser_magnum",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<SwordItem> LASER_MAGNUM_SWORD = ITEMS.register("laser_magnum_sword",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    
    public static final DeferredItem<SwordItem> MASKY_BLADE = ITEMS.register("masky_blade",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<SwordItem> MASKY_ROD = ITEMS.register("masky_rod",
			() -> new BaseDualSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).IsDualWeapon().AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<SwordItem> MASKY_TONFA = ITEMS.register("masky_tonfa",
			() -> new BaseSwordItem(Tiers.DIAMOND, 6, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<BaseThrowableItem> MASKY_ROTOR = ITEMS.register("masky_rotor",
			() -> new BaseThrowableItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).IsShuriken().AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));
    public static final DeferredItem<SwordItem> MASKY_RIBBON = ITEMS.register("masky_ribbon",
			() -> new BaseSwordItem(Tiers.DIAMOND, 6, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MASKMAN).ChangeRepairItem(MASKMAN_LOGO.get()));


	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}

}