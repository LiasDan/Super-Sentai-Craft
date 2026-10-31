package com.liasdan.supersentaicraft.items.sentai_30;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.effect.EffectCore;
import com.liasdan.supersentaicraft.items.OtherItems;
import com.liasdan.supersentaicraft.items.RangerTabs;
import com.liasdan.supersentaicraft.items.sentai_30.gingaman.BullRiotItem;
import com.liasdan.supersentaicraft.items.sentai_30.gingaman.GingaBraceItem;
import com.liasdan.supersentaicraft.items.others.BaseBlasterItem;
import com.liasdan.supersentaicraft.items.others.BaseItem;
import com.liasdan.supersentaicraft.items.others.BaseSwordItem;
import com.liasdan.supersentaicraft.items.others.RangerArmorItem;
import com.liasdan.supersentaicraft.items.others.RangerFormChangeItem;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class GingamanItems {

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SuperSentaiCraftCore.MODID);
    
	public static final DeferredItem<Item> GINGAMAN_LOGO = ITEMS.register("gingaman_logo",
    		() -> new BaseItem(new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN));

	public static final DeferredItem<Item> RED_GINGA_MEDAL = ITEMS.register("red_ginga_medal",
            () -> new RangerFormChangeItem(new Item.Properties(),"","ginga_red","gingaman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.SLASH, 40, 2,true,false))
			.alsoChange2ndSlot(OtherItems.BLANK_FORM.get()).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.GINGAMAN));
    
	public static final DeferredItem<Item> GREEN_GINGA_MEDAL = ITEMS.register("green_ginga_medal",
            () -> new RangerFormChangeItem(new Item.Properties(),"","ginga_green","gingaman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.SLASH, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.FLYING, 40, 2,true,false))
			.alsoChange2ndSlot(OtherItems.BLANK_FORM.get()).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.GINGAMAN));
    
	public static final DeferredItem<Item> BLUE_GINGA_MEDAL = ITEMS.register("blue_ginga_medal",
            () -> new RangerFormChangeItem(new Item.Properties(),"","ginga_blue","gingaman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.SLASH, 40, 2,true,false))
			.alsoChange2ndSlot(OtherItems.BLANK_FORM.get()).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.GINGAMAN));
    
	public static final DeferredItem<Item> YELLOW_GINGA_MEDAL = ITEMS.register("yellow_ginga_medal",
            () -> new RangerFormChangeItem(new Item.Properties(),"","ginga_yellow","gingaman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.SLASH, 40, 2,true,false))
			.alsoChange2ndSlot(OtherItems.BLANK_FORM.get()).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.GINGAMAN));
    
	public static final DeferredItem<Item> PINK_GINGA_MEDAL = ITEMS.register("pink_ginga_medal",
            () -> new RangerFormChangeItem(new Item.Properties(),"","ginga_pink","gingaman_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.SLASH, 40, 2,true,false))
			.alsoChange2ndSlot(OtherItems.BLANK_FORM.get()).changeBeltModel("rangerbeltextra.geo.json").AddToTabList(RangerTabs.GINGAMAN));
    
	public static final DeferredItem<Item> BLACK_KNIGHT_CORE = ITEMS.register("black_knight_core",
            () -> new RangerFormChangeItem(new Item.Properties().rarity(Rarity.UNCOMMON),"","black_knight","black_knight_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
            		new MobEffectInstance(EffectCore.SLASH, 40, 2,true,false))
            .hasCape().changeModel("black_knight.geo.json").changeBeltModel("black_knight_belt.geo.json").AddToTabList(RangerTabs.GINGAMAN));
    
    public static final DeferredItem<Item> GINGA_NO_HIKARI = ITEMS.register("lights_of_ginga",
            () -> new RangerFormChangeItem(new Item.Properties().rarity(Rarity.RARE),"_beast_armor_shine","ginga_red","beast_armor_shine_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 4,true,false),
            		new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
            		new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 4,true,false),
            		new MobEffectInstance(MobEffects.JUMP, 400, 3,true,false))
            .changeSlot(2).changeBeltModel("rangerbeltextra.geo.json").changeModel("gingaman_juusoukou.geo.json")
            .addCompatibilityList(new String[] {"ginga_green","ginga_blue","ginga_yellow","ginga_pink"}).AddToTabList(RangerTabs.GINGAMAN));
    
    public static final DeferredItem<Item> GINGAMAN_HELMET = ITEMS.register("gingaman_head",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<Item> GINGAMAN_CHESTPLATE = ITEMS.register("gingaman_torso",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<Item> GINGAMAN_LEGGINGS = ITEMS.register("gingaman_legs",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    
    public static final DeferredItem<Item> RED_GINGA_BRACE = ITEMS.register("red_ginga_brace",
    		() -> new GingaBraceItem(ArmorMaterials.DIAMOND,"ginga_red",RED_GINGA_MEDAL,GINGAMAN_HELMET,GINGAMAN_CHESTPLATE,GINGAMAN_LEGGINGS,new Item.Properties())
    		.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<Item> GREEN_GINGA_BRACE = ITEMS.register("green_ginga_brace",
    		() -> new GingaBraceItem(ArmorMaterials.DIAMOND,"ginga_green",GREEN_GINGA_MEDAL,GINGAMAN_HELMET,GINGAMAN_CHESTPLATE,GINGAMAN_LEGGINGS,new Item.Properties())
    		.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<Item> BLUE_GINGA_BRACE = ITEMS.register("blue_ginga_brace",
    		() -> new GingaBraceItem(ArmorMaterials.DIAMOND,"ginga_blue",BLUE_GINGA_MEDAL,GINGAMAN_HELMET,GINGAMAN_CHESTPLATE,GINGAMAN_LEGGINGS,new Item.Properties())
    		.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<Item> YELLOW_GINGA_BRACE = ITEMS.register("yellow_ginga_brace",
    		() -> new GingaBraceItem(ArmorMaterials.DIAMOND,"ginga_yellow",YELLOW_GINGA_MEDAL,GINGAMAN_HELMET,GINGAMAN_CHESTPLATE,GINGAMAN_LEGGINGS,new Item.Properties())
    		.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<Item> PINK_GINGA_BRACE = ITEMS.register("pink_ginga_brace",
    		() -> new GingaBraceItem(ArmorMaterials.DIAMOND,"ginga_pink",PINK_GINGA_MEDAL,GINGAMAN_HELMET,GINGAMAN_CHESTPLATE,GINGAMAN_LEGGINGS,new Item.Properties())
    		.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));

    public static final DeferredItem<Item> BLACK_KNIGHT_BULL_RIOT = ITEMS.register("black_knight_bull_riot",
    		() -> new BullRiotItem(ArmorMaterials.DIAMOND,"black_knight",BLACK_KNIGHT_CORE,GINGAMAN_HELMET,GINGAMAN_CHESTPLATE,GINGAMAN_LEGGINGS,new Item.Properties().rarity(Rarity.UNCOMMON))
    		.AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    
    public static final DeferredItem<SwordItem> SEIJUUKEN = ITEMS.register("starbeast_sword",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(SuperSentaiCraftCore.FORM_WEAPON_ITEM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    
    public static final DeferredItem<SwordItem> KIBA_CUTTER = ITEMS.register("kiba_cutter",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<BaseBlasterItem> KIBA_SHOT = ITEMS.register("kiba_shot",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<SwordItem> KIBA_CLAW = ITEMS.register("kiba_claw",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<SwordItem> KIBA_KNIFE = ITEMS.register("kiba_knife",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<BaseBlasterItem> KIBA_ARROW = ITEMS.register("kiba_arrow",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 2, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
	
    public static final DeferredItem<BaseBlasterItem> JUUGEKIBOU_RED = ITEMS.register("beast_attack_rod_red",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 10, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).AddToTabList(SuperSentaiCraftCore.FORM_WEAPON_ITEM).AddToTabList(SuperSentaiCraftCore.FORM_WEAPON_ITEM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<BaseBlasterItem> JUUGEKIBOU_GREEN = ITEMS.register("beast_attack_rod_green",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 10, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).AddToTabList(SuperSentaiCraftCore.FORM_WEAPON_ITEM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<BaseBlasterItem> JUUGEKIBOU_BLUE = ITEMS.register("beast_attack_rod_blue",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 10, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).AddToTabList(SuperSentaiCraftCore.FORM_WEAPON_ITEM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<BaseBlasterItem> JUUGEKIBOU_YELLOW = ITEMS.register("beast_attack_rod_yellow",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 10, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).AddToTabList(SuperSentaiCraftCore.FORM_WEAPON_ITEM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
    public static final DeferredItem<BaseBlasterItem> JUUGEKIBOU_PINK = ITEMS.register("beast_attack_rod_pink",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 10, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).AddToTabList(SuperSentaiCraftCore.FORM_WEAPON_ITEM).AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));
	
    public static final DeferredItem<BaseBlasterItem> BULL_RIOT = ITEMS.register("bull_riot",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties().rarity(Rarity.UNCOMMON)).isChanger(BLACK_KNIGHT_BULL_RIOT.get()).IsSwordGun().AddToTabList(RangerTabs.GINGAMAN).ChangeRepairItem(GINGAMAN_LOGO.get()));

	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}

}