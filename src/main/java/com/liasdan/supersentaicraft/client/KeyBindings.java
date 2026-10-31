package com.liasdan.supersentaicraft.client;

import com.liasdan.supersentaicraft.SuperSentaiCraftCore;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.settings.KeyConflictContext;

public class KeyBindings {
    public static final KeyBindings INSTANCE = new KeyBindings();

    private static final String CATEGORY = "key.categories." + SuperSentaiCraftCore.MODID;

    public final KeyMapping AbilityKeyOne = new KeyMapping(
            "key." + SuperSentaiCraftCore.MODID + ".ability_one",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_C, -1),
            CATEGORY
    );

    public final KeyMapping AbilityKeyTwo = new KeyMapping(
            "key." + SuperSentaiCraftCore.MODID + ".ability_two",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_V, -1),
            CATEGORY
    );

    public final KeyMapping PoseKey = new KeyMapping(
            "key."+ SuperSentaiCraftCore.MODID +".pose",
            KeyConflictContext.IN_GAME,
            InputConstants.getKey(InputConstants.KEY_G, -1),
            CATEGORY
    );
}


