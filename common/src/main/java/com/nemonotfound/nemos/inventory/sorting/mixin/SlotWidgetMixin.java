package com.nemonotfound.nemos.inventory.sorting.mixin;

import com.nemonotfound.nemos.inventory.sorting.helper.SortingWidgetGetter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin {
    @Inject(method = "extractTooltipForNextRenderPass", at = @At("HEAD"), cancellable = true)
    private void suppressTooltipDuringTransfer(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (Minecraft.getInstance().gui.screen() instanceof SortingWidgetGetter sortingScreen
                && !sortingScreen.nemosInventorySorting$shouldDisplayTooltip()) {
            ci.cancel();
        }
    }
}
