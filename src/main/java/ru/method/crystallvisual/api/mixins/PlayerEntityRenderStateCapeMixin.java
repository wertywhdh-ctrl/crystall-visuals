package ru.method.crystallvisual.api.mixins;

import net.minecraft.class_10055;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CapeSimulation;
import ru.method.crystallvisual.api.accessor.CapeSimulationStateAccessor;

@Mixin(value={class_10055.class})
public class PlayerEntityRenderStateCapeMixin
implements CapeSimulationStateAccessor {
    @Unique
    private CapeSimulation crystallvisual$capeSimulation;
    @Unique
    private float crystallvisual$capeTickDelta;
    @Unique
    private boolean crystallvisual$capeCrouching;

    @Override
    public CapeSimulation crystallvisual$capeSimulation() {
        return this.crystallvisual$capeSimulation;
    }

    @Override
    public void crystallvisual$setCapeSimulation(CapeSimulation capeSimulation) {
        this.crystallvisual$capeSimulation = capeSimulation;
    }

    @Override
    public float crystallvisual$capeTickDelta() {
        return this.crystallvisual$capeTickDelta;
    }

    @Override
    public void crystallvisual$setCapeTickDelta(float f) {
        this.crystallvisual$capeTickDelta = f;
    }

    @Override
    public boolean crystallvisual$capeCrouching() {
        return this.crystallvisual$capeCrouching;
    }

    @Override
    public void crystallvisual$setCapeCrouching(boolean bl) {
        this.crystallvisual$capeCrouching = bl;
    }
}

