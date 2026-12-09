package io.github.xfacthd.pinghud.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.xfacthd.pinghud.CustomPlayerTabOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Hud.class)
abstract class MixinHud {
    @WrapOperation(method = "<init>", at = @At(value = "NEW", target = "net/minecraft/client/gui/components/PlayerTabOverlay"))
    private static PlayerTabOverlay pinghud$replaceTabOverlay(Minecraft minecraft, Hud hud, Operation<PlayerTabOverlay> original) {
        return new CustomPlayerTabOverlay(minecraft, hud);
    }
}
