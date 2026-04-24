package org.mdis.chaos_gates_mod.mixin;

import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextIconButtonWidget;
import net.minecraft.text.TextContent;
import net.minecraft.text.TranslatableTextContent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenBottomButtonsMixin {

    private static final int BOTTOM_MARGIN = 36;

    @Inject(method = "init", at = @At("TAIL"))
    private void chaos_gates_mod$moveOptionsAndQuit(CallbackInfo ci) {
        TitleScreen screen = (TitleScreen) (Object) this;

        for (Element element : ((ScreenAccessor) screen).chaos_gates_mod$getChildren()) {
            if (element instanceof ClickableWidget widget && isBottomRowWidget(widget)) {
                widget.setY(screen.height - widget.getHeight() - BOTTOM_MARGIN);
            }
        }
    }

    private static boolean isBottomRowWidget(ClickableWidget widget) {
        if (widget instanceof TextIconButtonWidget) {
            return true;
        }

        if (widget instanceof ButtonWidget) {
            TextContent content = widget.getMessage().getContent();
            if (!(content instanceof TranslatableTextContent translatable)) {
                return false;
            }

            String key = translatable.getKey();
            return "menu.options".equals(key) || "menu.quit".equals(key);
        }

        return false;
    }
}
