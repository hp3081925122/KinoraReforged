package com.kinorareforged;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(KinoraReforged.MOD_ID)
public final class KinoraReforged {
    public static final String MOD_ID = "kinora_reforged";

    public KinoraReforged() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, KinoraConfig.SPEC, "kinora_reforged-boss.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, KinoraClientConfig.SPEC, "kinora_reforged-client.toml");
        ModSounds.SOUNDS.register(modBus);
        ModParticles.register(modBus);
        KinoraNetwork.register();
        ModItems.ITEMS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        ModMenus.register(modBus);
        ModEntities.register(modBus);
        MinecraftForge.EVENT_BUS.addListener(KinoraPlayerEvents::playerTick);
        MinecraftForge.EVENT_BUS.addListener(KinoraCombatEvents::onLivingDeath);
        MinecraftForge.EVENT_BUS.addListener(KinoraTrades::registerWanderingTrades);
        MinecraftForge.EVENT_BUS.addListener(KinoraTrades::onEntityInteract);
        MinecraftForge.EVENT_BUS.addListener(KinoraScythe::playerTick);
        MinecraftForge.EVENT_BUS.addListener(KinoraScythe::onAttackEntity);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            modBus.addListener(com.kinorareforged.client.KinoraRenderers::register);
            modBus.addListener(com.kinorareforged.client.KinoraReforgedClient::onClientSetup);
            modBus.addListener(com.kinorareforged.client.MantydHelmetModel::registerLayers);
            modBus.addListener(com.kinorareforged.client.KinoraParticles::register);
            MinecraftForge.EVENT_BUS.addListener(com.kinorareforged.client.KinoraCameraShake::clientTick);
            MinecraftForge.EVENT_BUS.addListener(com.kinorareforged.client.KinoraCameraShake::computeAngles);
            MinecraftForge.EVENT_BUS.addListener(com.kinorareforged.client.KinoraScytheClient::onAttackKey);
        }
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
