package com.liasdan.supersentaicraft.items.sentai_30;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.items.OtherItems;
import com.liasdan.supersentaicraft.items.RangerTabs;
import com.liasdan.supersentaicraft.items.others.*;
import com.liasdan.supersentaicraft.items.sentai_30.gogo_v.GoGoBraceItem;
import com.liasdan.supersentaicraft.items.sentai_30.gogo_v.TailInjectorItem;
import com.liasdan.supersentaicraft.items.sentai_30.gogo_v.VModeBraceItem;
import com.liasdan.supersentaicraft.items.sentai_30.gogo_v.ZeekCrystalItem;
import com.liasdan.supersentaicraft.items.sentai_30.megaranger.BattleraizerItem;
import com.liasdan.supersentaicraft.items.sentai_30.megaranger.DegitaizerItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MegarangerItems {

	public static String[] MEGARANGER = new String[] {"mega_red","mega_black","mega_blue","mega_yellow","mega_pink"};

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SuperSentaiCraftCore.MODID);
    
	public static final DeferredItem<Item> MEGARANGER_LOGO = ITEMS.register("megaranger_logo",
    		() -> new BaseItem(new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER));
	public static final DeferredItem<Item> NEZIRANGER_LOGO = ITEMS.register("neziranger_logo",
			() -> new BaseItem(new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> DATA_CARD = ITEMS.register("data_card",
			() -> new RangerFormChangeItem(new Item.Properties(),"","mega_silver","nezi_silver_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 3,true,false),
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false))
			.changeRiderName("nezi_silver").AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> MEGA_RED_DISK_NEZI = ITEMS.register("mega_red_disk_nezi",
			() -> new RangerFormChangeItem(new Item.Properties(),"_mega","nezi_red","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false))
			.changeBeltModel("rangerbeltextra.geo.json"));

	public static final DeferredItem<Item> MEGA_RED_DISK = ITEMS.register("mega_red_disk",
            () -> new RangerFormChangeItem(new Item.Properties(),"","mega_red","megaranger_belt",
            		new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
            		new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false))
			.resetFormToBase().changeBeltModel("rangerbeltextra.geo.json").addAlternative(MEGA_RED_DISK_NEZI.get()).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> MEGA_BLACK_DISK_NEZI = ITEMS.register("mega_black_disk_nezi",
			() -> new RangerFormChangeItem(new Item.Properties(),"_mega","nezi_black","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false))
			.changeBeltModel("rangerbeltextra.geo.json"));

	public static final DeferredItem<Item> MEGA_BLACK_DISK = ITEMS.register("mega_black_disk",
			() -> new RangerFormChangeItem(new Item.Properties(),"","mega_black","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false))
			.resetFormToBase().changeBeltModel("rangerbeltextra.geo.json").addAlternative(MEGA_BLACK_DISK_NEZI.get()).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> MEGA_BLUE_DISK_NEZI = ITEMS.register("mega_blue_disk_nezi",
			() -> new RangerFormChangeItem(new Item.Properties(),"_mega","nezi_blue","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false))
			.changeBeltModel("rangerbeltextra.geo.json"));

	public static final DeferredItem<Item> MEGA_BLUE_DISK = ITEMS.register("mega_blue_disk",
			() -> new RangerFormChangeItem(new Item.Properties(),"","mega_blue","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false))
			.resetFormToBase().changeBeltModel("rangerbeltextra.geo.json").addAlternative(MEGA_BLUE_DISK_NEZI.get()).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> MEGA_YELLOW_DISK_NEZI = ITEMS.register("mega_yellow_disk_nezi",
			() -> new RangerFormChangeItem(new Item.Properties(),"_mega","nezi_yellow","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 3,true,false))
			.changeBeltModel("rangerbeltextra.geo.json"));

	public static final DeferredItem<Item> MEGA_YELLOW_DISK = ITEMS.register("mega_yellow_disk",
			() -> new RangerFormChangeItem(new Item.Properties(),"","mega_yellow","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 3,true,false))
			.resetFormToBase().changeBeltModel("rangerbeltextra.geo.json").addAlternative(MEGA_YELLOW_DISK_NEZI.get()).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> MEGA_PINK_DISK_NEZI = ITEMS.register("mega_pink_disk_nezi",
			() -> new RangerFormChangeItem(new Item.Properties(),"_mega","nezi_pink","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false))
			.changeBeltModel("rangerbeltextra.geo.json"));

	public static final DeferredItem<Item> MEGA_PINK_DISK = ITEMS.register("mega_pink_disk",
			() -> new RangerFormChangeItem(new Item.Properties(),"","mega_pink","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false))
			.resetFormToBase().changeBeltModel("rangerbeltextra.geo.json").addAlternative(MEGA_PINK_DISK_NEZI.get()).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> MEGA_SILVER_DISK = ITEMS.register("mega_silver_disk",
			() -> new RangerFormChangeItem(new Item.Properties(),"","mega_silver","mega_silver_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 3,true,false),
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false)).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> MEGA_TECTOR_DISK = ITEMS.register("mega_tector_disk",
			() -> new RangerFormChangeItem(new Item.Properties(),"mega_tector","mega_red","megaranger_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 4,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false))
			.changeSlot(2).changeBeltModel("rangerbeltextra.geo.json").addCompatibilityList(MEGARANGER).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> NEZI_PHANTOM_SPIRIT = ITEMS.register("nezi_phantom_spirit",
			() -> new RangerFormChangeItem(new Item.Properties(),"","nezi_red","nezi_red_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0,true,false)).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> NEZI_VULGAR_SPIRIT = ITEMS.register("nezi_vulgar_spirit",
			() -> new RangerFormChangeItem(new Item.Properties(),"","nezi_black","nezi_black_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false)).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> NEZI_BIZARRE_SPIRIT = ITEMS.register("nezi_bizarre_spirit",
			() -> new RangerFormChangeItem(new Item.Properties(),"","nezi_blue","nezi_blue_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2,true,false)).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> NEZI_SOPHIA_SPIRIT = ITEMS.register("nezi_sophia_spirit",
			() -> new RangerFormChangeItem(new Item.Properties(),"","nezi_yellow","nezi_yellow_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 3,true,false)).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> NEZI_JEALOUS_SPIRIT = ITEMS.register("nezi_jealous_spirit",
			() -> new RangerFormChangeItem(new Item.Properties(),"","nezi_pink","nezi_pink_belt",
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DIG_SPEED, 40, 2,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0,true,false)).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<Item> MEGARANGER_HELMET = ITEMS.register("megaranger_head",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
    public static final DeferredItem<Item> MEGARANGER_CHESTPLATE = ITEMS.register("megaranger_torso",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
    public static final DeferredItem<Item> MEGARANGER_LEGGINGS = ITEMS.register("megaranger_legs",
            () -> new RangerArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
    
    public static final DeferredItem<Item> RED_DEGITAIZER = ITEMS.register("red_digitaizer",
    		() -> new DegitaizerItem(ArmorMaterials.DIAMOND,"mega_red",MEGA_RED_DISK,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties())
					.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<Item> BLACK_DEGITAIZER = ITEMS.register("black_digitaizer",
			() -> new DegitaizerItem(ArmorMaterials.DIAMOND,"mega_black",MEGA_BLACK_DISK,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties())
					.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<Item> BLUE_DEGITAIZER = ITEMS.register("blue_digitaizer",
			() -> new DegitaizerItem(ArmorMaterials.DIAMOND,"mega_blue",MEGA_BLUE_DISK,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties())
					.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<Item> YELLOW_DEGITAIZER = ITEMS.register("yellow_digitaizer",
			() -> new DegitaizerItem(ArmorMaterials.DIAMOND,"mega_yellow",MEGA_YELLOW_DISK,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties())
					.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<Item> PINK_DEGITAIZER = ITEMS.register("pink_digitaizer",
			() -> new DegitaizerItem(ArmorMaterials.DIAMOND,"mega_pink",MEGA_PINK_DISK,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties())
					.addExtraBaseFormItems(OtherItems.BLANK_FORM).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<Item> KEITAIZER = ITEMS.register("keitaizer",
			() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"mega_silver",MEGA_SILVER_DISK,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));

	public static final DeferredItem<Item> NEZI_RED_BELT = ITEMS.register("nezi_red_belt",
			() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"nezi_red",NEZI_PHANTOM_SPIRIT,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(DATA_CARD.get()));
	public static final DeferredItem<Item> NEZI_BLACK_BELT = ITEMS.register("nezi_black_belt",
			() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"nezi_black",NEZI_VULGAR_SPIRIT,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(DATA_CARD.get()));
	public static final DeferredItem<Item> NEZI_BLUE_BELT = ITEMS.register("nezi_blue_belt",
			() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"nezi_blue",NEZI_BIZARRE_SPIRIT,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(DATA_CARD.get()));
	public static final DeferredItem<Item> NEZI_YELLOW_BELT = ITEMS.register("nezi_yellow_belt",
			() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"nezi_yellow",NEZI_SOPHIA_SPIRIT,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(DATA_CARD.get()));
	public static final DeferredItem<Item> NEZI_PINK_BELT = ITEMS.register("nezi_pink_belt",
			() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"nezi_pink",NEZI_JEALOUS_SPIRIT,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(DATA_CARD.get()));
	public static final DeferredItem<Item> NEZI_SILVER_BELT = ITEMS.register("nezi_silver_belt",
			() -> new RangerChangerItem(ArmorMaterials.DIAMOND,"nezi_silver",DATA_CARD,MEGARANGER_HELMET,MEGARANGER_CHESTPLATE,MEGARANGER_LEGGINGS,new Item.Properties()).overrideBeltText("nezi_silver_belt").AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(DATA_CARD.get()));

	public static final DeferredItem<Item> BATTLERAIZER = ITEMS.register("battleraizer",
			() -> new BattleraizerItem(new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER));

	public static final DeferredItem<BaseBlasterItem> MEGA_SHOT = ITEMS.register("mega_shot",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> MEGA_MAGNUM = ITEMS.register("mega_magnum",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> MEGA_SNIPER = ITEMS.register("mega_sniper",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).KeepDifItem(MEGA_MAGNUM.get()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));

	public static final DeferredItem<SwordItem> DRILL_SABER = ITEMS.register("drill_saber",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<SwordItem> MEGA_ROD = ITEMS.register("mega_rod",
			() -> new BaseSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<SwordItem> MEGA_TOMAHAWK = ITEMS.register("mega_tomahawk",
			() -> new BaseSwordItem(Tiers.DIAMOND, 6, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> MEGA_SLING = ITEMS.register("mega_sling",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> MEGA_CAPTURE = ITEMS.register("mega_capture",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));

	public static final DeferredItem<BaseBlasterItem> DRILL_SNIPER = ITEMS.register("drill_sniper",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).IsSuperGun().KeepDifItem(DRILL_SABER.get()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> ROD_SNIPER = ITEMS.register("rod_sniper",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).IsSuperGun().KeepDifItem(MEGA_ROD.get()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> TOMAHAWK_SNIPER = ITEMS.register("tomahawk_sniper",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).IsSuperGun().KeepDifItem(MEGA_TOMAHAWK.get()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> SLING_SNIPER = ITEMS.register("sling_sniper",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).IsSuperGun().KeepDifItem(MEGA_SLING.get()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> CAPTURE_SNIPER = ITEMS.register("capture_sniper",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).IsSuperGun().KeepDifItem(MEGA_CAPTURE.get()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));

	public static final DeferredItem<BaseBlasterItem> DRILL_SNIPER_CUSTOM = ITEMS.register("drill_sniper_custom",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> MULTI_ATTACK_RIFLE = ITEMS.register("multi_attack_rifle",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).setProjectile(BaseBlasterItem.BlasterProjectile.LARGE_FIREBALL).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));

	public static final DeferredItem<BaseBlasterItem> SILVER_BLAZER = ITEMS.register("silver_blazer",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).IsSwordGun().AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));

	public static final DeferredItem<SwordItem> NEZI_SABER = ITEMS.register("nezi_saber",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<SwordItem> NEZI_ROD = ITEMS.register("nezi_rod",
			() -> new BaseSwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<SwordItem> NEZI_TOMAHAWK = ITEMS.register("nezi_tomahawk",
			() -> new BaseSwordItem(Tiers.DIAMOND, 6, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> NEZI_SLING = ITEMS.register("nezi_sling",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 0, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> NEZI_ARROW = ITEMS.register("nezi_arrow",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 2, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));
	public static final DeferredItem<BaseBlasterItem> NEZI_BLAZER = ITEMS.register("nezi_blazer",
			() -> new BaseBlasterItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties()).AddToTabList(RangerTabs.MEGARANGER).ChangeRepairItem(MEGARANGER_LOGO.get()));

	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}

}