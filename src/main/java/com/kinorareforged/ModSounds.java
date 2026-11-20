package com.kinorareforged;

import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, KinoraReforged.MOD_ID);
    public static final RegistryObject<SoundEvent> KINORA_BOSS_THEME = register("kinorabosstheme");
    public static final RegistryObject<SoundEvent> MANTYD_INTRO_FIGHT = register("mantydintrofight");
    public static final RegistryObject<SoundEvent> KINORA_INTRO_BETTER = register("kinoraintrobetter");
    public static final RegistryObject<SoundEvent> MANTYD_FLUTE_SOUND = register("mantydflutesound");
    public static final RegistryObject<SoundEvent> MANTYD_TALK_1 = register("mantydtalk1");
    public static final RegistryObject<SoundEvent> MANTYD_TALK_2 = register("mantydtalk2");

    private static RegistryObject<SoundEvent> register(String path) {
        return SOUNDS.register(path, () -> SoundEvent.createVariableRangeEvent(KinoraReforged.id(path)));
    }

    private ModSounds() {
    }
}
