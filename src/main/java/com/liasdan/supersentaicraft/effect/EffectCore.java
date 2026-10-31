package com.liasdan.supersentaicraft.effect;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;

import com.liasdan.supersentaicraft.world.attribute.Attributes;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EffectCore {

	public static final DeferredRegister<MobEffect> EFFECT = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, SuperSentaiCraftCore.MODID);

	public static final Holder<MobEffect> BOOST = EFFECT.register("boost",
			() -> new 	BoostEffect(MobEffectCategory.BENEFICIAL, 0xff0015));

	public static final Holder<MobEffect> ANTIPOISON = EFFECT.register("anti_poison",
			() -> new 	AntiPoisonEffect(MobEffectCategory.BENEFICIAL, 0x8532a8));

	public static final Holder<MobEffect> SLASH= EFFECT.register("slash",
			() -> new 	SlashEffect(MobEffectCategory.BENEFICIAL, 0x21daff));

	public static final Holder<MobEffect> SHOTBOOST= EFFECT.register("shot_boost",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0x21daff));

	public static final Holder<MobEffect> PUNCH= EFFECT.register("punch",
			() -> new 	PunchEffect(MobEffectCategory.BENEFICIAL, 0x1d8519));

	public static final Holder<MobEffect> FIREPUNCH= EFFECT.register("fire_punch",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xf7c208));

	public static final Holder<MobEffect> FLYING= EFFECT.register("flying",
			() -> new 	BasicEffect(MobEffectCategory.BENEFICIAL, 0xffffff)
					.addAttributeModifier(NeoForgeMod.CREATIVE_FLIGHT, ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "effect.flying"), 1, AttributeModifier.Operation.ADD_VALUE) );

	public static final Holder<MobEffect> FIRESLASH= EFFECT.register("fire_slash",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xf7c208));

	public static final Holder<MobEffect> SMALL= EFFECT.register("small",
			() -> new BasicEffect(MobEffectCategory.NEUTRAL, 0x1d8519)
					.addAttributeModifier(net.minecraft.world.entity.ai.attributes.Attributes.SCALE, ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "effect.small"), -0.1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

	public static final Holder<MobEffect> BIG= EFFECT.register("big",
			() -> new BasicEffect(MobEffectCategory.NEUTRAL, 0x1d8519)
					.addAttributeModifier(net.minecraft.world.entity.ai.attributes.Attributes.SCALE, ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "effect.big"), 1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

	public static final Holder<MobEffect> SMOKE= EFFECT.register("smoke",
			() -> new 	SmokeEffect(MobEffectCategory.BENEFICIAL, 0xf7fada));

	public static final Holder<MobEffect> FROSTWALKER= EFFECT.register("frost_walker",
			() -> new 	FrostWalkerEffect(MobEffectCategory.BENEFICIAL, 0xf7fada));

	public static final Holder<MobEffect>  EXPLOSIONPUNCH= EFFECT.register("explosion_punch",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xf7c208));

	public static final Holder<MobEffect> EXPLODE = EFFECT.register("explode",
			() -> new ExplodeEffect(MobEffectCategory.HARMFUL, 0x565656));

	public static final Holder<MobEffect> ELECTRIC_SHOCK = EFFECT.register("electric_shock",
			() -> new ElectricShockEffect(MobEffectCategory.HARMFUL, 0x76ecff));

	public static final Holder<MobEffect>  REFLECT= EFFECT.register("reflect",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xd1d1d1));

	public static final Holder<MobEffect>  EXPLOSIONSHOT= EFFECT.register("explosion_shot",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xf7c208));

	public static final Holder<MobEffect>  THUNDERSHOT= EFFECT.register("thunder_shot",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0x76ecff));

	public static final Holder<MobEffect>  THUNDERPUNCH= EFFECT.register("thunder_punch",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0x76ecff));

	public static final Holder<MobEffect> FLAT= EFFECT.register("flat",
			() -> new BasicEffect(MobEffectCategory.NEUTRAL, 0xf7fada)
					.addAttributeModifier(Attributes.PLAYER_SIZE_Z, ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "effect.flat"), -0.96F, AttributeModifier.Operation.ADD_VALUE));

	public static final Holder<MobEffect>  STRETCH= EFFECT.register("stretch",
			() -> new BasicEffect(MobEffectCategory.NEUTRAL, 0xf78d95)
					.addAttributeModifier(Attributes.PLAYER_SIZE_Y, ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "effect.stretch"), 0.5F, AttributeModifier.Operation.ADD_VALUE));

	public static final Holder<MobEffect>  WIDE= EFFECT.register("wide",
			() -> new 	WideEffect(MobEffectCategory.NEUTRAL, 0x87ce87)
					.addAttributeModifier(Attributes.PLAYER_SIZE_X, ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "effect.wide"), 0.5F, AttributeModifier.Operation.ADD_VALUE));

	public static final Holder<MobEffect> LOW_GRAVITY= EFFECT.register("low_gravity",
			() -> new LowGravityEffect(MobEffectCategory.NEUTRAL, 0x1d8519)
					.addAttributeModifier(net.minecraft.world.entity.ai.attributes.Attributes.GRAVITY, ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "effect.low_gravity"), -0.1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

	public static final Holder<MobEffect> GLIDE = EFFECT.register("glide",
			() -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xd368fa));

	public static final Holder<MobEffect> CLIMBING= EFFECT.register("climbing",
			() -> new BasicEffect(MobEffectCategory.NEUTRAL, 0xffffff)
					.addAttributeModifier(Attributes.CLIMBING, ResourceLocation.fromNamespaceAndPath(SuperSentaiCraftCore.MODID, "effect.climbing"), 1F, AttributeModifier.Operation.ADD_VALUE));

	public static final Holder<MobEffect> RED_BUSTER_WEAKNESS= EFFECT.register("red_buster_weakness",
			() -> new RedBusterWeaknessEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

	public static final Holder<MobEffect> RED_BUSTER= EFFECT.register("red_buster",
			() -> new RedBusterEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

	public static final Holder<MobEffect> MORPHIN_PARTICLE_EFFECT= EFFECT.register("morphin_particle",
			() -> new MorphinParticleEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

	public static final Holder<MobEffect> BLUE_BUSTER_WEAKNESS= EFFECT.register("blue_buster_weakness",
			() -> new BlueBusterWeaknessEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

	public static final Holder<MobEffect> YELLOW_BUSTER_WEAKNESS= EFFECT.register("yellow_buster_weakness",
			() -> new YellowBusterWeaknessEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

	public static final Holder<MobEffect> YELLOW_BUSTER_PC= EFFECT.register("yellow_buster_pc",
			() -> new YellowBusterPCEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

	public static final Holder<MobEffect> NINJA_SMOKE= EFFECT.register("ninja_smoke",
			() -> new NinjaSmokeEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

	public static final Holder<MobEffect> FORM_TIMEOUT = EFFECT.register("form_timeout",
			() -> new UncurableEffect(MobEffectCategory.HARMFUL, 0xffffff));

	public static final Holder<MobEffect> FORM_LOCK = EFFECT.register("form_lock",
			() -> new UncurableEffect(MobEffectCategory.HARMFUL, 0xffffff));

	public static void register(IEventBus eventBus) {
		EFFECT.register(eventBus);
	}

}