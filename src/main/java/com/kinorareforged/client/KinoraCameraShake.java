package com.kinorareforged.client;

import com.kinorareforged.KinoraClientConfig;
import net.minecraft.util.Mth;
import org.hp.hpslib.camera.HpsCameraShake;

// 委托 HPSlib 全局镜头震动引擎处理，保留本模组客户端屏震倍率配置并受全局上限与总开关约束。
public final class KinoraCameraShake {
    public static void start(float newStrength, int newDuration) {
        float scaled = newStrength * KinoraClientConfig.SCREEN_SHAKE.get().floatValue();
        if (scaled <= 0.0F || newDuration <= 0) {
            return;
        }
        HpsCameraShake.shake(Mth.clamp(scaled * 0.5F, 0.0F, 1.0F), newDuration);
    }

    private KinoraCameraShake() {
    }
}
