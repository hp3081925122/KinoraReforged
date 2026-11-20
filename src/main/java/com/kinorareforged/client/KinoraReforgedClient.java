package com.kinorareforged.client;

import com.kinorareforged.ModMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public final class KinoraReforgedClient {
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> MenuScreens.register(ModMenus.TALK_1.get(), TalkScreen::new));
    }

    private KinoraReforgedClient() {
    }
}
