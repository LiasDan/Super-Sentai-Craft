package com.liasdan.supersentaicraft.recipe;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, SuperSentaiCraftCore.MODID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, SuperSentaiCraftCore.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BoonboomCarProgrammerRecipe>> BOONBOOM_CAR_PROGRAMMER_SERIALIZER =
            SERIALIZERS.register("boonboom_car_programmer", () -> new RecipeSerializer<BoonboomCarProgrammerRecipe>() {
                @Override
                public com.mojang.serialization.MapCodec<BoonboomCarProgrammerRecipe> codec() {
                    return BoonboomCarProgrammerRecipe.CODEC;
                }

                @Override
                public net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, BoonboomCarProgrammerRecipe> streamCodec() {
                    return BoonboomCarProgrammerRecipe.STREAM_CODEC;
                }
            });

    public static final DeferredHolder<RecipeType<?>, RecipeType<BoonboomCarProgrammerRecipe>> BOONBOOM_CAR_PROGRAMMER_TYPE =
            TYPES.register("boonboom_car_programmer", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "boonboom_car_programmer";
                }
            });

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}
