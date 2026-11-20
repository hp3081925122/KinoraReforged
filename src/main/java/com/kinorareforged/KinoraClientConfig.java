package com.kinorareforged;

import net.minecraftforge.common.ForgeConfigSpec;

public final class KinoraClientConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.DoubleValue SCREEN_SHAKE;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        SCREEN_SHAKE = builder.comment("Kinora 技能镜头震动强度倍率，0 为关闭 / Kinora skill screen shake multiplier, 0 disables it").defineInRange("screenShake", 1.0D, 0.0D, 3.0D);
        SPEC = builder.build();
    }

    private KinoraClientConfig() {
    }
}
