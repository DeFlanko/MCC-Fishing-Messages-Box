package com.deflanko.MCCFishingMessages.mixin;

import com.deflanko.MCCFishingMessages.MCCFishingMessagesMod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class HudMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void renderFishingMessages(GuiGraphicsExtractor context, CallbackInfo ci) {
        if (MCCFishingMessagesMod.CLIENT.player != null
                && MCCFishingMessagesMod.isOnMCCIsland()
                && MCCFishingMessagesMod.fishingChatBox != null) {
            double mouseX = MCCFishingMessagesMod.CLIENT.mouseHandler.getScaledXPos(
                    MCCFishingMessagesMod.CLIENT.getWindow());
            double mouseY = MCCFishingMessagesMod.CLIENT.mouseHandler.getScaledYPos(
                    MCCFishingMessagesMod.CLIENT.getWindow());
            MCCFishingMessagesMod.fishingChatBox.render(context, mouseX, mouseY);
        }
    }
}
