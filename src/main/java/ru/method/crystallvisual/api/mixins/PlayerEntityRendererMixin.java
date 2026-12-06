package ru.method.crystallvisual.api.mixins;

import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3883;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5617;
import net.minecraft.class_583;
import net.minecraft.class_591;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.crystallvisual.CrystallVisual;
import ru.method.crystallvisual.modules.impl.client.AllSkinsModule;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CapeSimulation;
import ru.method.crystallvisual.api.accessor.CapeSimulationAccessor;
import ru.method.crystallvisual.api.accessor.CapeSimulationStateAccessor;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CosmeticFeatureRenderer;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CosmeticPreviewContext;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CosmeticsService;
import ru.method.crystallvisual.util.PlayerNameSanitizer;
import ru.method.crystallvisual.modules.impl.render.SelfNametagsModule;
import ru.method.crystallvisual.util.StreamerTextSanitizer;

@Mixin(value={class_1007.class})
public abstract class PlayerEntityRendererMixin
extends class_922<class_742, class_10055, class_591> {
    protected PlayerEntityRendererMixin(class_5617.class_5618 class_56182, class_591 class_5912, float f) {
        super(class_56182, class_5912, f);
    }

    @Inject(method={"<init>"}, at={@At(value="RETURN")})
    private void crystallvisual$registerCosmeticFeatures(class_5617.class_5618 class_56182, boolean bl, CallbackInfo callbackInfo) {
        this.method_4046(new CosmeticFeatureRenderer((class_3883<class_10055, class_591>)this));
    }

    @Inject(method={"updateRenderState(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V"}, at={@At(value="RETURN")})
    private void crystallvisual$applyCosmeticCape(class_742 class_7422, class_10055 class_100552, float f, CallbackInfo callbackInfo) {
        class_2960 class_29602;
        if (class_7422 == null || class_100552 == null || class_100552.field_53520 == null) {
            return;
        }
        CrystallVisual crystallVisual = CrystallVisual.getInstance();
        CosmeticsService cosmeticsService = crystallVisual == null ? null : crystallVisual.getCosmeticsService();
        class_2960 class_29603 = class_29602 = cosmeticsService == null ? null : cosmeticsService.c(class_7422.method_5667(), class_7422.method_7334().getName());
        if (class_29602 != null) {
            class_8685 class_86852 = class_100552.field_53520;
            class_100552.field_53520 = new class_8685(class_86852.comp_1626(), class_86852.comp_1911(), class_29602, class_86852.comp_1628(), class_86852.comp_1629(), class_86852.comp_1630());
            class_100552.field_53532 = true;
        }
        this.crystallvisual$attachCapeSimulation(class_7422, class_100552, f);
    }

    private void crystallvisual$attachCapeSimulation(class_742 class_7422, class_10055 class_100552, float f) {
        if (!(class_100552 instanceof CapeSimulationStateAccessor)) {
            return;
        }
        CapeSimulationStateAccessor capeSimulationStateAccessor = (CapeSimulationStateAccessor)class_100552;
        if (class_100552.field_53333 || !class_100552.field_53532 || class_100552.field_53520 == null || class_100552.field_53520.comp_1627() == null) {
            capeSimulationStateAccessor.crystallvisual$setCapeSimulation(null);
            return;
        }
        CapeSimulation capeSimulation = ((CapeSimulationAccessor)class_7422).crystallvisual$capeSimulation();
        capeSimulation.b((class_1657)class_7422);
        capeSimulationStateAccessor.crystallvisual$setCapeSimulation(capeSimulation);
        capeSimulationStateAccessor.crystallvisual$setCapeTickDelta(f);
        capeSimulationStateAccessor.crystallvisual$setCapeCrouching(class_7422.method_18276());
    }

    @Inject(method={"updateRenderState(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V"}, at={@At(value="RETURN")})
    private void crystallvisual$applyAllSkins(class_742 class_7422, class_10055 class_100552, float f, CallbackInfo callbackInfo) {
        if (class_100552 == null || class_100552.field_53520 == null) {
            return;
        }
        class_2960 class_29602 = AllSkinsModule.it();
        if (class_29602 == null) {
            return;
        }
        class_8685 class_86852 = class_100552.field_53520;
        class_100552.field_53520 = new class_8685(class_29602, class_86852.comp_1911(), class_86852.comp_1627(), class_86852.comp_1628(), class_86852.comp_1629(), class_86852.comp_1630());
    }

    @Inject(method={"updateRenderState(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V"}, at={@At(value="RETURN")})
    private void crystallvisual$sanitizeSelfRenderState(class_742 class_7422, class_10055 class_100552, float f, CallbackInfo callbackInfo) {
        boolean bl;
        if (class_100552 == null) {
            return;
        }
        if (CosmeticPreviewContext.aP()) {
            class_100552.field_53337 = null;
            class_100552.field_53525 = null;
            class_100552.field_53529 = null;
            return;
        }
        CrystallVisual crystallVisual = CrystallVisual.getInstance();
        class_310 class_3102 = class_310.method_1551();
        if (crystallVisual == null || class_3102 == null || class_3102.field_1724 == null || class_7422 != class_3102.field_1724) {
            return;
        }
        SelfNametagsModule selfNametagsModule = crystallVisual.getModuleManager().getModule(SelfNametagsModule.class);
        boolean bl2 = bl = selfNametagsModule != null && selfNametagsModule.isToggle();
        if (!bl) {
            return;
        }
        class_100552.field_53334 = false;
        if (class_100552.field_53337 != null) {
            class_100552.field_53337 = StreamerTextSanitizer.n(class_100552.field_53337);
        }
    }

    @Inject(method={"renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void crystallvisual$skipCosmeticPreviewPlayerLabel(CallbackInfo callbackInfo) {
        if (CosmeticPreviewContext.aP()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, at={@At(value="HEAD")}, require=0)
    private void crystallvisual$beginSelfNametagRender(class_10055 class_100552, class_2561 class_25612, class_4587 class_45872, class_4597 class_45972, int n, CallbackInfo callbackInfo) {
        if (CosmeticPreviewContext.aP()) {
            return;
        }
        if (this.crystallvisual$isSelfNametagState(class_100552)) {
            StreamerTextSanitizer.sz();
        }
    }

    @Inject(method={"renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, at={@At(value="RETURN")}, require=0)
    private void crystallvisual$endSelfNametagRender(class_10055 class_100552, class_2561 class_25612, class_4587 class_45872, class_4597 class_45972, int n, CallbackInfo callbackInfo) {
        if (this.crystallvisual$isSelfNametagState(class_100552)) {
            StreamerTextSanitizer.sA();
        }
    }

    @ModifyVariable(method={"renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"}, at=@At(value="HEAD"), argsOnly=true, ordinal=0, require=0)
    private class_2561 crystallvisual$sanitizePlayerLabel(class_2561 class_25612, class_10055 class_100552, class_2561 class_25613, class_4587 class_45872, class_4597 class_45972, int n) {
        CrystallVisual crystallVisual = CrystallVisual.getInstance();
        class_310 class_3102 = class_310.method_1551();
        class_2561 class_25614 = class_25612;
        if (crystallVisual != null && class_3102 != null && class_3102.field_1724 != null && class_100552 != null) {
            SelfNametagsModule selfNametagsModule = crystallVisual.getModuleManager().getModule(SelfNametagsModule.class);
            String string = class_3102.field_1724.method_7334().getName();
            class_25614 = selfNametagsModule != null && selfNametagsModule.isToggle() && string != null && class_100552.field_53529 != null && class_100552.field_53529.equalsIgnoreCase(string) ? StreamerTextSanitizer.n(class_25612) : StreamerTextSanitizer.m(class_25612);
        } else {
            class_25614 = StreamerTextSanitizer.m(class_25612);
        }
        if (class_100552 != null && class_100552.field_53529 != null) {
            class_25614 = PlayerNameSanitizer.b(class_25614, null, class_100552.field_53529);
        }
        return class_25614;
    }

    private boolean crystallvisual$isSelfNametagState(class_10055 class_100552) {
        CrystallVisual crystallVisual = CrystallVisual.getInstance();
        class_310 class_3102 = class_310.method_1551();
        if (crystallVisual == null || class_3102 == null || class_3102.field_1724 == null || class_100552 == null) {
            return false;
        }
        SelfNametagsModule selfNametagsModule = crystallVisual.getModuleManager().getModule(SelfNametagsModule.class);
        String string = class_3102.field_1724.method_7334().getName();
        return selfNametagsModule != null && selfNametagsModule.isToggle() && string != null && class_100552.field_53529 != null && class_100552.field_53529.equalsIgnoreCase(string);
    }
}
