package ru.method.crystallvisual.api.mixins;

import net.minecraft.class_10042;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ru.method.crystallvisual.api.accessor.ItemEntityRenderStateAccessor;

@Mixin(value={class_10042.class})
public class LivingEntityRenderStateMixin
implements ItemEntityRenderStateAccessor {
    @Unique
    private boolean crystallvisual$isPlayer;
    @Unique
    private float crystallvisual$hitColorStrength;

    @Override
    public boolean crystallvisual$isPlayer() {
        return this.crystallvisual$isPlayer;
    }

    @Override
    public void crystallvisual$setPlayer(boolean bl) {
        this.crystallvisual$isPlayer = bl;
    }

    @Override
    public float crystallvisual$getHitColorStrength() {
        return this.crystallvisual$hitColorStrength;
    }

    @Override
    public void crystallvisual$setHitColorStrength(float f) {
        this.crystallvisual$hitColorStrength = f;
    }
}

