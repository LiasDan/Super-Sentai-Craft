package com.liasdan.supersentaicraft.blockentity;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.blocks.RangerBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SuperSentaiCraftCore.MODID);

    public static final Supplier<BlockEntityType<BoonboomCarProgrammerEntity>> BOONBOOM_CAR_PROGRAMMER_BE =
            BLOCK_ENTITIES.register("boonboom_car_programmer_be", () -> BlockEntityType.Builder.of(
                    BoonboomCarProgrammerEntity::new, RangerBlocks.BOONBOOM_CAR_PROGRAMMER.get()).build(null));

    public static void register(IEventBus eventBus) { BLOCK_ENTITIES.register(eventBus);}
}
