package ru.method.crystallvisual.api.mixins;

import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.crystallvisual.CrystallVisual;
import ru.method.crystallvisual.modules.impl.render.NoRenderModule;
import ru.method.crystallvisual.render.ServerEntryRenderer;
import ru.method.crystallvisual.screen.clickgui.ClickGui;
import ru.method.crystallvisual.utils.debug.RenderProfiler;
import ru.method.crystallvisual.utils.render.LiquidGlassReflectionCache;

@Mixin(value={class_437.class})
public abstract class ScreenMixin {
    @Shadow
    protected class_310 field_22787;

    @Inject(method={"setInitialFocus"}, at={@At(value="HEAD")}, cancellable=true)
    private void crystallvisual$guardNullClient(CallbackInfo callbackInfo) {
        if (this.field_22787 == null) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"render"}, at={@At(value="HEAD")})
    private void crystallvisual$captureLiquidGlassBackdrop(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        if ((Object)this instanceof ClickGui) {
            LiquidGlassReflectionCache.captureClickGuiBackdrop(true);
        }
    }

    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    private void crystallvisual$connectFlowSkin(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        class_437 class_4372 = (class_437)(Object)this;
        if (!ServerEntryRenderer.b(class_4372)) {
            return;
        }
        callbackInfo.cancel();
        ServerEntryRenderer.a(class_3322, n, n2, ServerEntryRenderer.c(class_4372), ServerEntryRenderer.qa(), ServerEntryRenderer.qb(), false);
    }

    @Inject(method={"render"}, at={@At(value="TAIL")})
    private void crystallvisual$renderProfilerOverlay(class_332 class_3322, int n, int n2, float f, CallbackInfo callbackInfo) {
        RenderProfiler.renderOverlay(class_3322);
    }

    @Inject(method={"renderInGameBackground"}, at={@At(value="HEAD")}, cancellable=true)
    private void crystallvisual$hideInventoryBackground(class_332 class_3322, CallbackInfo callbackInfo) {
        if (!((Object)this instanceof class_465)) {
            return;
        }
        CrystallVisual crystallVisual = CrystallVisual.getInstance();
        if (crystallVisual == null || crystallVisual.getModuleManager() == null) {
            return;
        }
        NoRenderModule noRenderModule = crystallVisual.getModuleManager().getModule(NoRenderModule.class);
        if (noRenderModule != null && noRenderModule.isToggled() && ((Boolean)noRenderModule.Fg.jT()).booleanValue()) {
            callbackInfo.cancel();
        }
    }
}
