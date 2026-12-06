package ru.method.crystallvisual.modules.impl.client;

import net.minecraft.class_2960;
import ru.method.crystallvisual.CrystallVisual;
import ru.method.crystallvisual.module.Module;
import ru.method.crystallvisual.module.ModuleCategory;

public class AllSkinsModule
extends Module {
    public static final class_2960 yO = CrystallVisual.id("textures/allskins/rudi.png");

    public AllSkinsModule() {
        super("AllSkins", ModuleCategory.qn);
    }

    public static class_2960 it() {
        CrystallVisual crystallVisual = CrystallVisual.getInstance();
        if (crystallVisual == null || crystallVisual.getModuleManager() == null) {
            return null;
        }
        AllSkinsModule allSkinsModule = crystallVisual.getModuleManager().getModule(AllSkinsModule.class);
        return allSkinsModule != null && allSkinsModule.isToggle() ? yO : null;
    }
}

