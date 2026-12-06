package ru.method.crystallvisual.api.mixins;

import net.minecraft.class_10039;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ru.method.crystallvisual.api.accessor.LivingEntityRenderStateAccessor;

@Mixin(value={class_10039.class})
public class ItemEntityRenderStateMixin
implements LivingEntityRenderStateAccessor {
    @Unique
    private boolean crystallvisual$onGround;
    @Unique
    private float crystallvisual$horizontalSpeed;
    @Unique
    private float crystallvisual$verticalSpeed;
    @Unique
    private float crystallvisual$xRotation;
    @Unique
    private float crystallvisual$yRotation;
    @Unique
    private boolean crystallvisual$additionalOffset;

    @Override
    public boolean crystallvisual$isOnGround() {
        return this.crystallvisual$onGround;
    }

    @Override
    public void crystallvisual$setOnGround(boolean bl) {
        this.crystallvisual$onGround = bl;
    }

    @Override
    public float crystallvisual$getHorizontalSpeed() {
        return this.crystallvisual$horizontalSpeed;
    }

    @Override
    public void crystallvisual$setHorizontalSpeed(float f) {
        this.crystallvisual$horizontalSpeed = f;
    }

    @Override
    public float crystallvisual$getVerticalSpeed() {
        return this.crystallvisual$verticalSpeed;
    }

    @Override
    public void crystallvisual$setVerticalSpeed(float f) {
        this.crystallvisual$verticalSpeed = f;
    }

    @Override
    public float crystallvisual$getXRotation() {
        return this.crystallvisual$xRotation;
    }

    @Override
    public void crystallvisual$setXRotation(float f) {
        this.crystallvisual$xRotation = f;
    }

    @Override
    public float crystallvisual$getYRotation() {
        return this.crystallvisual$yRotation;
    }

    @Override
    public void crystallvisual$setYRotation(float f) {
        this.crystallvisual$yRotation = f;
    }

    @Override
    public boolean crystallvisual$hasAdditionalOffset() {
        return this.crystallvisual$additionalOffset;
    }

    @Override
    public void crystallvisual$setAdditionalOffset(boolean bl) {
        this.crystallvisual$additionalOffset = bl;
    }
}

