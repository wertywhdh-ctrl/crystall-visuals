package ru.method.crystallvisual.managers.system;

import ru.method.crystallvisual.api.setting.Setting;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import ru.method.crystallvisual.CrystallVisual;
import ru.method.crystallvisual.api.events.impl.EventMouse;
import ru.method.crystallvisual.modules.impl.client.AllSkinsModule;
import ru.method.crystallvisual.modules.impl.render.AspectRatioModule;
import ru.method.crystallvisual.modules.impl.client.AuctionHelperModule;
import ru.method.crystallvisual.modules.impl.player.AutoAcceptModule;
import ru.method.crystallvisual.modules.impl.player.AutoNearModule;
import ru.method.crystallvisual.modules.impl.player.AutoRelistModule;
import ru.method.crystallvisual.modules.impl.player.AutoReplyModule;
import ru.method.crystallvisual.modules.impl.player.AutoSpecModule;
import ru.method.crystallvisual.modules.impl.combat.AutoSwapModule;
import ru.method.crystallvisual.modules.impl.render.BlockOverlayModule;
import ru.method.crystallvisual.modules.impl.player.ChatHelperModule;
import ru.method.crystallvisual.modules.impl.render.ChinaHatModule;
import ru.method.crystallvisual.input.ClickGuiKeyHandler;
import ru.method.crystallvisual.modules.impl.movement.ClickGuiWalkModule;
import ru.method.crystallvisual.modules.impl.player.ClickPearlModule;
import ru.method.crystallvisual.modules.impl.player.CommandDelayModule;
import ru.method.crystallvisual.modules.impl.player.CoordInviteModule;
import ru.method.crystallvisual.modules.impl.player.CosmeticsModule;
import ru.method.crystallvisual.modules.impl.player.CrasherModule;
import ru.method.crystallvisual.modules.impl.render.CrosshairModule;
import ru.method.crystallvisual.modules.impl.render.CustomHitBoxModule;
import ru.method.crystallvisual.modules.impl.render.CustomVitalsModule;
import ru.method.crystallvisual.modules.impl.render.DamageParticlesModule;
import ru.method.crystallvisual.modules.impl.player.DeathCoordsModule;
import ru.method.crystallvisual.modules.impl.client.DiscordRpcModule;
import ru.method.crystallvisual.modules.impl.render.DrochkaModule;
import ru.method.crystallvisual.modules.impl.client.ElementsModule;
import ru.method.crystallvisual.modules.impl.player.ElytraSwapModule;
import ru.method.crystallvisual.modules.impl.player.FakePlayerModule;
import ru.method.crystallvisual.modules.impl.player.FastExpModule;
import ru.method.crystallvisual.modules.impl.render.FogBlurModule;
import ru.method.crystallvisual.modules.impl.render.FortniteDamageModule;
import ru.method.crystallvisual.modules.impl.render.FreeLookModule;
import ru.method.crystallvisual.modules.impl.combat.FriendHelperModule;
import ru.method.crystallvisual.modules.impl.render.FullbrightModule;
import ru.method.crystallvisual.modules.impl.player.FunTimeHelperModule;
import ru.method.crystallvisual.modules.impl.render.HandsModule;
import ru.method.crystallvisual.modules.impl.render.HitColorModule;
import ru.method.crystallvisual.modules.impl.render.HitRangeModule;
import ru.method.crystallvisual.modules.impl.player.HitSoundModule;
import ru.method.crystallvisual.modules.impl.player.HolyWorldHelperModule;
import ru.method.crystallvisual.modules.impl.player.ItemHelperModule;
import ru.method.crystallvisual.modules.impl.render.ItemPhysicsModule;
import ru.method.crystallvisual.modules.impl.player.ItemPickupModule;
import ru.method.crystallvisual.modules.impl.render.ItemRadiusModule;
import ru.method.crystallvisual.modules.impl.player.ItemScrollerModule;
import ru.method.crystallvisual.modules.impl.render.JumpCirclesModule;
import ru.method.crystallvisual.input.KeyBind;
import ru.method.crystallvisual.api.event.KeyInputEvent;
import ru.method.crystallvisual.modules.impl.render.KillEffectModule;
import ru.method.crystallvisual.modules.impl.render.KillStreakModule;
import ru.method.crystallvisual.modules.impl.player.LockSlotModule;
import ru.method.crystallvisual.modules.impl.player.LowArmorNotifyModule;
import ru.method.crystallvisual.modules.impl.player.MineHelperModule;
import ru.method.crystallvisual.api.accessor.MinecraftClientAccess;
import ru.method.crystallvisual.module.Module;
import ru.method.crystallvisual.module.ModuleCategory;
import ru.method.crystallvisual.modules.impl.render.MotionBlurModule;
import ru.method.crystallvisual.api.event.MouseScrollEvent;
import ru.method.crystallvisual.modules.impl.movement.MovementHelperModule;
import ru.method.crystallvisual.modules.impl.render.NoRenderModule;
import ru.method.crystallvisual.modules.impl.render.ParticlesModule;
import ru.method.crystallvisual.modules.impl.client.PartyModule;
import ru.method.crystallvisual.modules.impl.player.PlayerUtilsModule;
import ru.method.crystallvisual.modules.impl.player.PotionTrackerModule;
import ru.method.crystallvisual.modules.impl.player.PvpSaveModule;
import ru.method.crystallvisual.modules.impl.player.ReallyWorldHelperModule;
import ru.method.crystallvisual.modules.impl.player.ScoreboardHealthModule;
import ru.method.crystallvisual.modules.impl.client.SecretDupeModule;
import ru.method.crystallvisual.modules.impl.render.SelfNametagsModule;
import ru.method.crystallvisual.api.setting.SettingPersistence;
import ru.method.crystallvisual.modules.impl.combat.ShiftTapModule;
import ru.method.crystallvisual.modules.impl.player.ShulkerTooltipModule;
import ru.method.crystallvisual.modules.impl.render.SkyChangerModule;
import ru.method.crystallvisual.modules.impl.player.SoundsModule;
import ru.method.crystallvisual.modules.impl.movement.SprintModule;
import ru.method.crystallvisual.modules.impl.client.StreamerModeModule;
import ru.method.crystallvisual.modules.impl.render.SwingAnimationModule;
import ru.method.crystallvisual.modules.impl.player.TapeMouseModule;
import ru.method.crystallvisual.modules.impl.render.TargetEspModule;
import ru.method.crystallvisual.modules.impl.player.TotemCounterModule;
import ru.method.crystallvisual.modules.impl.player.TotemTrackerModule;
import ru.method.crystallvisual.modules.impl.render.TrailsModule;
import ru.method.crystallvisual.modules.impl.render.TrajectoriesModule;
import ru.method.crystallvisual.modules.impl.player.UseTrackerModule;
import ru.method.crystallvisual.modules.impl.render.ViewModelModule;
import ru.method.crystallvisual.modules.impl.player.WaypointsModule;
import ru.method.crystallvisual.modules.impl.render.WorldModule;
import ru.method.crystallvisual.modules.impl.render.ZoomModule;
import ru.method.crystallvisual.modules.impl.client.UI;

public class ModuleManager
implements MinecraftClientAccess {
    private final List<Module> modules = new ArrayList<Module>();
    private final Map<Class<? extends Module>, Module> moduleLookup = new HashMap<Class<? extends Module>, Module>();
    private final Map<ModuleCategory, List<Module>> modulesByCategory = new LinkedHashMap<ModuleCategory, List<Module>>();
    private final List<ModuleCategory> categories = List.of(ModuleCategory.values());

    public ModuleManager() {
        CrystallVisual.getInstance().getEventHandler().subscribe((Object)this);
        for (ModuleCategory moduleCategory : ModuleCategory.values()) {
            this.modulesByCategory.put(moduleCategory, new ArrayList());
        }
        this.addModules(new SprintModule(), new TrajectoriesModule(), new ChinaHatModule(), new MovementHelperModule(), new UI(), new DiscordRpcModule(), new NoRenderModule(), new ItemScrollerModule(), new TargetEspModule(), new AllSkinsModule(), new HitRangeModule(), new SelfNametagsModule(), new AutoSwapModule(), new ShiftTapModule(), new AspectRatioModule(), new CustomHitBoxModule(), new BlockOverlayModule(), new HandsModule(), new ItemHelperModule(), new ElytraSwapModule(), new DamageParticlesModule(), new ParticlesModule(), new FogBlurModule(), new MotionBlurModule(), new TrailsModule(), new WorldModule(), new SwingAnimationModule(), new FullbrightModule(), new ZoomModule(), new FreeLookModule(), new JumpCirclesModule(), new ItemPhysicsModule(), new FunTimeHelperModule(), new FriendHelperModule(), new ReallyWorldHelperModule(), new AutoNearModule(), new AutoRelistModule(), new AuctionHelperModule(), new AutoSpecModule(), new CoordInviteModule(), new DeathCoordsModule(), new ChatHelperModule(), new ClickPearlModule(), new CommandDelayModule(), new ItemPickupModule(), new LowArmorNotifyModule(), new LockSlotModule(), new MineHelperModule(), new PlayerUtilsModule(), new PvpSaveModule(), new TapeMouseModule(), new WaypointsModule(), new PartyModule(), new AutoAcceptModule(), new HolyWorldHelperModule(), new PotionTrackerModule(), new UseTrackerModule(), new HitSoundModule(), new SoundsModule(), new KillEffectModule(), new KillStreakModule(), new ViewModelModule(), new ScoreboardHealthModule(), new StreamerModeModule(), new ClickGuiWalkModule(), new TotemTrackerModule(), new TotemCounterModule(), new ShulkerTooltipModule(), new ItemRadiusModule(), new DrochkaModule(), new SkyChangerModule(), new HitColorModule(), new CrosshairModule(), new FortniteDamageModule(), new CustomVitalsModule(), new FastExpModule(), new AutoReplyModule(), new FakePlayerModule(), new SecretDupeModule(), new ElementsModule(), new CosmeticsModule(), new CrasherModule(), new ru.method.crystallvisual.modules.impl.render.SuperResolutionModule());
        for (Module module : this.modules) {
            SettingPersistence.a(module, module.getSettings(), module.getName());
        }
    }

    private void addModules(Module ... moduleArray) {
        for (Module module : moduleArray) {
            this.modules.add(module);
            this.moduleLookup.put(module.getClass(), module);
            this.modulesByCategory.computeIfAbsent(module.getCategory(), moduleCategory -> new ArrayList()).add(module);
        }
    }

    @EventHandler
    public void onKey(KeyInputEvent keyInputEvent) {
        if (CrystallVisual.getInstance().isPanic()) {
            return;
        }
        if (keyInputEvent.getAction() == 1) {
            Object object;
            int n = keyInputEvent.c();
            if (n < 0) {
                return;
            }
            UI uI = this.getModule(UI.class);
            if (uI != null && (object = uI.getBind()) != null && (ClickGuiKeyHandler.a(uI, n) || ((KeyBind)object).af(n))) {
                return;
            }
            if (Module.fullNullCheck() || ModuleManager.aiG.field_1755 != null) {
                return;
            }
            for (Module module : this.modules) {
                KeyBind keyBind;
                if (module instanceof UI || (keyBind = module.getBind()).isEmpty() || keyBind.jW() || keyBind.c() != n) continue;
                module.toggle();
            }
        }
    }

    @EventHandler
    public void onMouse(EventMouse eventMouse) {
        if (Module.fullNullCheck() || ModuleManager.aiG.field_1755 != null || CrystallVisual.getInstance().isPanic()) {
            return;
        }
        if (eventMouse.getAction() == 1) {
            int n = eventMouse.getButton();
            if (n < 0) {
                return;
            }
            for (Module module : this.modules) {
                KeyBind keyBind = module.getBind();
                if (keyBind.isEmpty() || !keyBind.jW() || keyBind.c() != n) continue;
                module.toggle();
            }
        }
    }

    @EventHandler
    public void onScroll(MouseScrollEvent mouseScrollEvent) {
        if (Module.fullNullCheck() || ModuleManager.aiG.field_1755 != null || CrystallVisual.getInstance().isPanic()) {
            return;
        }
        double d = mouseScrollEvent.h();
        if (d == 0.0) {
            return;
        }
        for (Module module : this.modules) {
            if (module instanceof UI || !module.getBind().c(d)) continue;
            module.toggle();
        }
    }

    public List<Module> getModules(ModuleCategory moduleCategory) {
        return this.modulesByCategory.getOrDefault((Object)moduleCategory, List.of());
    }

    public List<ModuleCategory> getCategories() {
        return this.categories;
    }

    public <T extends Module> T getModule(Class<T> clazz) {
        return (T)this.moduleLookup.get(clazz);
    }

    @Generated
    public List<Module> getModules() {
        return this.modules;
    }

    @Generated
    public Map<Class<? extends Module>, Module> getModuleLookup() {
        return this.moduleLookup;
    }

    @Generated
    public Map<ModuleCategory, List<Module>> getModulesByCategory() {
        return this.modulesByCategory;
    }
}

