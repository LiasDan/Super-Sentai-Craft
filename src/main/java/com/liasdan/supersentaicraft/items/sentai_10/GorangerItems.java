package com.liasdan.supersentaicraft.items.sentai_10;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.effect.EffectCore;
import com.liasdan.supersentaicraft.items.RangerTabs;
import com.liasdan.supersentaicraft.items.sentai_10.goranger.GorangerBeltItem;
import com.liasdan.supersentaicraft.items.others.*;

import com.liasdan.supersentaicraft.particle.ModParticles;
import com.liasdan.supersentaicraft.util.AnimationUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class GorangerItems {

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SuperSentaiCraftCore.MODID);
    
	public static final DeferredItem<Item> GORANGER_LOGO = ITEMS.register("goranger_logo",
    		() -> new BaseItem(new Item.Properties()).AddToTabList(RangerTabs.GORANGER));

	public static final DeferredItem<Item> AKA_STAR = ITEMS.register("aka_star",
            () -> new RangerFormChangeItem(new Item.Properties(),"","akaranger","akaranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape().changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.GORANGER));

	public static final DeferredItem<Item> AO_STAR = ITEMS.register("ao_star",
            () -> new RangerFormChangeItem(new Item.Properties(),"","aoranger","aoranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape().AddToTabList(RangerTabs.GORANGER));

	public static final DeferredItem<Item> KI_STAR = ITEMS.register("ki_star",
            () -> new RangerFormChangeItem(new Item.Properties(),"","kiranger","kiranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape().AddToTabList(RangerTabs.GORANGER));

	public static final DeferredItem<Item> MOMO_STAR = ITEMS.register("momo_star",
            () -> new RangerFormChangeItem(new Item.Properties(),"","momoranger","momoranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape().AddToTabList(RangerTabs.GORANGER));

	public static final DeferredItem<Item> MIDO_STAR = ITEMS.register("mido_star",
            () -> new RangerFormChangeItem(new Item.Properties(),"","midoranger","midoranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape().AddToTabList(RangerTabs.GORANGER));
    
	public static final DeferredItem<Item> AORANGER_MANGA = ITEMS.register("aoranger_manga",
            () -> new RangerFormChangeItem(new Item.Properties(),"_manga","aoranger","aoranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.BLUE_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape());
	
	public static final DeferredItem<Item> KIRANGER_MANGA = ITEMS.register("kiranger_manga",
            () -> new RangerFormChangeItem(new Item.Properties(),"_manga","kiranger","kiranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.YELLOW_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape());
	
	public static final DeferredItem<Item> MOMORANGER_MANGA = ITEMS.register("momoranger_manga",
            () -> new RangerFormChangeItem(new Item.Properties(),"_manga","momoranger","momoranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.PINK_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape());
	
	public static final DeferredItem<Item> MIDORANGER_MANGA = ITEMS.register("midoranger_manga",
            () -> new RangerFormChangeItem(new Item.Properties(),"_manga","midoranger","midoranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.GREEN_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape());
	
	public static final DeferredItem<Item> GORANGER_MANGA = ITEMS.register("goranger_manga",
            () -> new RangerFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON),"_manga","akaranger","akaranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.BOOST, 40, 2,true,false))
			{
				public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
					super.transformationEffect(itemstack, player, tick);
					if (tick == 30d) {
						AnimationUtil.playPose(player, "goranger.henshin");
					}
					if (tick == 25d) {
						((ServerLevel) player.level()).sendParticles(ModParticles.RED_SPARK_PARTICLES.get(), player.getX(), player.getY() + 1, player.getZ(), 100, 0, 0, 0, 1);
					}}
			}.setFormDelay(27).hasCape().changeBeltModel("rangerbeltextra.geo.json")
            .addAlternative(AORANGER_MANGA.get()).addAlternative(KIRANGER_MANGA.get()).addAlternative(MOMORANGER_MANGA.get()).addAlternative(MIDORANGER_MANGA.get())
            .AddToTabList(RangerTabs.GORANGER));
	
	public static final DeferredItem<Item> GORANGER_HELMET = ITEMS.register("goranger_head",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
    public static final DeferredItem<Item> GORANGER_CHESTPLATE = ITEMS.register("goranger_torso",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
    public static final DeferredItem<Item> GORANGER_LEGGINGS = ITEMS.register("goranger_legs",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
    
    public static final DeferredItem<Item> AKARANGER_BELT = ITEMS.register("akaranger_belt",
    		() -> new GorangerBeltItem(ArmorMaterials.DIAMOND,"akaranger",AKA_STAR,GORANGER_HELMET,GORANGER_CHESTPLATE,GORANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
    public static final DeferredItem<Item> AORANGER_BELT = ITEMS.register("aoranger_belt",
    		() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"aoranger",AO_STAR,GORANGER_HELMET,GORANGER_CHESTPLATE,GORANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
    public static final DeferredItem<Item> KIRANGER_BELT = ITEMS.register("kiranger_belt",
    		() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"kiranger",KI_STAR,GORANGER_HELMET,GORANGER_CHESTPLATE,GORANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
    public static final DeferredItem<Item> MOMORANGER_BELT = ITEMS.register("momoranger_belt",
    		() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"momoranger",MOMO_STAR,GORANGER_HELMET,GORANGER_CHESTPLATE,GORANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
    public static final DeferredItem<Item> MIDORANGER_BELT = ITEMS.register("midoranger_belt",
    		() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"midoranger",MIDO_STAR,GORANGER_HELMET,GORANGER_CHESTPLATE,GORANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));

	public static final DeferredItem<SwordItem> RED_BUTE = ITEMS.register("red_bute",
			() -> new BaseDualSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).IsTripleWeapon().AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	public static final DeferredItem<PickaxeItem> DRILL_BUTE = ITEMS.register("drill_bute",
			() -> new BasePickaxeItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> SILVER_SHOT = ITEMS.register("silver_shot",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	
	public static final DeferredItem<BaseBlasterItem> BLUE_CHERRY = ITEMS.register("blue_cherry",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 2, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> ULTRA_BLUE_CHERRY = ITEMS.register("ultra_blue_cherry",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	
	public static final DeferredItem<SwordItem> KI_STICKER = ITEMS.register("ki_sticker",
			() -> new BaseDualSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).IsTripleWeapon().AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	public static final DeferredItem<SwordItem> KI_STICKER_SHORT = ITEMS.register("ki_sticker_short",
			() -> new BaseDualSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).IsTripleWeapon().AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	public static final DeferredItem<Item> YTC = ITEMS.register("ytc",
    		() -> new BaseItem(new Item.Properties()).AddToTabList(RangerTabs.GORANGER));
	
	public static final DeferredItem<BaseThrowableItem> MOMO_CARD = ITEMS.register("momo_card",
			() -> new BaseThrowableItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).IsShuriken().AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	public static final DeferredItem<BaseExplosiveItem> EARRING_BOMB = ITEMS.register("earring_bomb",
			() -> new BaseExplosiveItem(new Item.Properties(), 1).AddToTabList(RangerTabs.GORANGER));
	public static final DeferredItem<Item> MOMO_MIRROR = ITEMS.register("momo_mirror",
    		() -> new BaseItem(new Item.Properties()).AddToTabList(RangerTabs.GORANGER));

	public static final DeferredItem<BaseBlasterItem> MIDO_PUNCHER = ITEMS.register("mido_puncher",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 2, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	public static final DeferredItem<BaseThrowableItem> MIDOMERANG = ITEMS.register("midomerang",
			() -> new BaseThrowableItem(Tiers.DIAMOND, 3, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));
	public static final DeferredItem<BaseThrowableItem> NEW_MIDOMERANG = ITEMS.register("new_midomerang",
			() -> new BaseThrowableItem(Tiers.DIAMOND, 12, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).AddToTabList(RangerTabs.GORANGER).ChangeRepairItem(GORANGER_LOGO.get()));

	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}

}