package org.mdis.chaos_gates_mod.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.RotatingCubeMapRenderer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;
import org.mdis.chaos_gates_mod.MainMenuBackgroundClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {

    private static final int MENU_Y_OFFSET = 220;

    protected TitleScreenMixin(Text title) {
        super(title);
    }

    @ModifyArg(
            method = "init",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/screen/TitleScreen;initWidgetsNormal(II)V"
            ),
            index = 0
    )
    private int chaos_gates_mod$moveMenuButtonsDown(int y) {

        return y + MENU_Y_OFFSET;
    }

    @Redirect(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/RotatingCubeMapRenderer;render(FF)V"
            )
    )
    private void chaos_gates_mod$skipVanillaPanorama(
            RotatingCubeMapRenderer renderer,
            float delta,
            float alpha
    ) {

    }

    @Inject(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/RotatingCubeMapRenderer;render(FF)V",
                    shift = At.Shift.AFTER
            )
    )
    private void chaos_gates_mod$drawCustomBackground(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta,
            CallbackInfo ci
    ) {
        context.drawTexture(
                MainMenuBackgroundClient.MENU_BG,
                0,
                0,
                0.0F,
                0.0F,
                this.width,
                this.height,
                this.width,
                this.height
        );
    }
}
