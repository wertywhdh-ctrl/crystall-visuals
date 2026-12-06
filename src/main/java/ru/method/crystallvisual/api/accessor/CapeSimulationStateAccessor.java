package ru.method.crystallvisual.api.accessor;

import ru.method.crystallvisual.modules.impl.render.cosmetic.CapeSimulation;

public interface CapeSimulationStateAccessor {
    public CapeSimulation crystallvisual$capeSimulation();

    public void crystallvisual$setCapeSimulation(CapeSimulation var1);

    public float crystallvisual$capeTickDelta();

    public void crystallvisual$setCapeTickDelta(float var1);

    public boolean crystallvisual$capeCrouching();

    public void crystallvisual$setCapeCrouching(boolean var1);
}

