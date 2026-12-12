package com.kuliiuu.fpstothetrasharchaic.mixins;

import net.minecraft.client.Minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.kuliiuu.fpstothetrasharchaic.DisplayThrottle;

@Mixin(Minecraft.class)
public class MixinMinecraft {

    @Redirect(
        method = "func_147120_f()V",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/Display;update()V", remap = false))
    private void fttt$update() {
        DisplayThrottle.update();
    }
}
