package com.liasdan.supersentaicraft.entity.init;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.liasdan.supersentaicraft.blockentity.BoonboomCarProgrammerEntity;
import com.liasdan.supersentaicraft.world.inventory.BoonboomCarProgrammerGuiMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(Registries.MENU, SuperSentaiCraftCore.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<BoonboomCarProgrammerGuiMenu>> BOONBOOM_CAR_PROGRAMMER_GUI = REGISTRY.register("boonboom_car_programmer_gui", () -> IMenuTypeExtension.create(BoonboomCarProgrammerGuiMenu::new));

    public static void register(IEventBus eventBus) {
        REGISTRY.register(eventBus);
    }
}