package ru.method.crystallvisual.modules.impl.client;

import ru.method.crystallvisual.module.Module;
import ru.method.crystallvisual.module.ModuleCategory;
import ru.method.crystallvisual.utils.client.discord.DiscordRichPresenceUtil;

public class DiscordRpcModule
extends Module {
    public DiscordRpcModule() {
        super("DiscordRPC", ModuleCategory.qn);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        DiscordRichPresenceUtil.discordrpc();
    }

    @Override
    public void onDisable() {
        super.onDisable();
        DiscordRichPresenceUtil.shutdownDiscord();
    }
}

