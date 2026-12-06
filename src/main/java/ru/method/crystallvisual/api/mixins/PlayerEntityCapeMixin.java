package ru.method.crystallvisual.api.mixins;

import net.minecraft.class_1657;
import net.minecraft.class_742;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CapeSimulation;
import ru.method.crystallvisual.api.accessor.CapeSimulationAccessor;

@Mixin(value={class_1657.class})
public class PlayerEntityCapeMixin
implements CapeSimulationAccessor {
    @Unique
    private CapeSimulation crystallvisual$capeSimulation;

    @Override
    public CapeSimulation crystallvisual$capeSimulation() {
        if (this.crystallvisual$capeSimulation == null) {
            this.crystallvisual$capeSimulation = new CapeSimulation();
        }
        return this.crystallvisual$capeSimulation;
    }

    @Inject(method={"updateCapeAngles"}, at={@At(value="HEAD")})
    private void crystallvisual$tickCapeSimulation(CallbackInfo callbackInfo) {
        PlayerEntityCapeMixin playerEntityCapeMixin = this;
        if ((Object)playerEntityCapeMixin instanceof class_742) {
            class_742 class_7422 = (class_742)(Object)playerEntityCapeMixin;
            this.crystallvisual$capeSimulation().c((class_1657)class_7422);
        }
    }
}
