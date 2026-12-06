package ru.method.crystallvisual.punchy.platform;

import ru.method.crystallvisual.punchy.platform.FabricClientPlatform;
import ru.method.crystallvisual.punchy.platform.FabricPlatformHelper;
import ru.method.crystallvisual.punchy.platform.services.IClientPlatform;
import ru.method.crystallvisual.punchy.platform.services.IPlatformHelper;

public final class Services {
    public static final IPlatformHelper PLATFORM = new FabricPlatformHelper();
    public static final IClientPlatform CLIENT = new FabricClientPlatform();

    private Services() {
    }
}

