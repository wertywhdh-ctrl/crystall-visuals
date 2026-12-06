package ru.method.crystallvisual.modules.impl.render.cosmetic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CosmeticDefinition;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CosmeticEffectType;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CosmeticModelAnchor;
import ru.method.crystallvisual.modules.impl.render.cosmetic.CosmeticSlot;

public final class CosmeticCatalog {
    private static final Map<String, CosmeticDefinition> cf = new LinkedHashMap<String, CosmeticDefinition>();
    private static final Map<CosmeticSlot, List<CosmeticDefinition>> cg = new EnumMap<CosmeticSlot, List<CosmeticDefinition>>(CosmeticSlot.class);

    private CosmeticCatalog() {
    }

    private static void a(CosmeticDefinition cosmeticDefinition) {
        cf.put(cosmeticDefinition.aA(), cosmeticDefinition);
        cg.computeIfAbsent(cosmeticDefinition.aB(), cosmeticSlot -> new ArrayList()).add(cosmeticDefinition);
    }

    public static Optional<CosmeticDefinition> ag(String string) {
        if (string == null || string.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(cf.get(string.trim().toLowerCase(Locale.ROOT)));
    }

    public static CosmeticDefinition a(String string, CosmeticSlot cosmeticSlot) {
        return CosmeticCatalog.ag(string).filter(cosmeticDefinition -> cosmeticDefinition.aB() == cosmeticSlot).orElseGet(() -> CosmeticCatalog.a(cosmeticSlot));
    }

    public static CosmeticDefinition a(CosmeticSlot cosmeticSlot) {
        List<CosmeticDefinition> list = cg.get((Object)cosmeticSlot);
        return list == null || list.isEmpty() ? CosmeticDefinition.a(cosmeticSlot) : list.getFirst();
    }

    public static List<CosmeticDefinition> b(CosmeticSlot cosmeticSlot) {
        List<CosmeticDefinition> list = cg.get((Object)cosmeticSlot);
        return list == null ? List.of(CosmeticCatalog.a(cosmeticSlot)) : Collections.unmodifiableList(list);
    }

    public static boolean b(String string, CosmeticSlot cosmeticSlot) {
        if (string == null || string.isBlank() || "none".equals(string.trim().toLowerCase(Locale.ROOT))) {
            return true;
        }
        if (cosmeticSlot == CosmeticSlot.dr && string.startsWith("laby:")) {
            return true;
        }
        return CosmeticCatalog.ag(string).map(cosmeticDefinition -> cosmeticDefinition.aB() == cosmeticSlot).orElse(false);
    }

    static {
        for (CosmeticSlot cosmeticSlot2 : CosmeticSlot.values()) {
            cg.computeIfAbsent(cosmeticSlot2, cosmeticSlot -> new ArrayList()).add(CosmeticDefinition.a(cosmeticSlot2));
        }
        
        // Capes
        CosmeticCatalog.a(CosmeticDefinition.a("crystall_signature", "cosmetics.cape.crystall", "cosmetics/capes/crystall_signature.png"));
        CosmeticCatalog.a(CosmeticDefinition.a("crystall_dark", "cosmetics.cape.dark", "cosmetics/capes/crystall_signature.png"));
        CosmeticCatalog.a(CosmeticDefinition.a("crystall_neon", "cosmetics.cape.neon", "cosmetics/capes/crystall_signature.png"));
        CosmeticCatalog.a(CosmeticDefinition.a("crystall_fire", "cosmetics.cape.fire", "cosmetics/capes/crystall_signature.png"));
        
        // Hats
        CosmeticCatalog.a(CosmeticDefinition.a("hat_crown", CosmeticSlot.ds, "cosmetics.hat.crown", "cosmetics/icons/crown.png", "cosmetics/models/hat_crown.json", CosmeticModelAnchor.cY));
        CosmeticCatalog.a(CosmeticDefinition.a("hat_horns", CosmeticSlot.ds, "cosmetics.hat.horns", "cosmetics/icons/horns.png", "cosmetics/models/hat_horns.json", CosmeticModelAnchor.cY));
        CosmeticCatalog.a(CosmeticDefinition.a("hat_cap", CosmeticSlot.ds, "cosmetics.hat.cap", "cosmetics/icons/cap.png", "cosmetics/models/hat_cap.json", CosmeticModelAnchor.cY));
        CosmeticCatalog.a(CosmeticDefinition.a("hat_halo", CosmeticSlot.ds, "cosmetics.hat.halo", "cosmetics/icons/crown.png", "cosmetics/models/hat_halo.json", CosmeticModelAnchor.cY));
        
        // Wings
        CosmeticCatalog.a(CosmeticDefinition.a("wings_angel", CosmeticSlot.dt, "cosmetics.wings.angel", "cosmetics/icons/angel.png", "cosmetics/models/wings_angel.json", CosmeticModelAnchor.cZ));
        CosmeticCatalog.a(CosmeticDefinition.a("wings_demon", CosmeticSlot.dt, "cosmetics.wings.demon", "cosmetics/icons/demon.png", "cosmetics/models/wings_demon.json", CosmeticModelAnchor.cZ));
        CosmeticCatalog.a(CosmeticDefinition.a("wings_crystal", CosmeticSlot.dt, "cosmetics.wings.crystal", "cosmetics/icons/angel.png", "cosmetics/models/wings_angel.json", CosmeticModelAnchor.cZ));
        CosmeticCatalog.a(CosmeticDefinition.a("wings_dragon", CosmeticSlot.dt, "cosmetics.wings.dragon", "cosmetics/icons/demon.png", "cosmetics/models/wings_demon.json", CosmeticModelAnchor.cZ));
        
        // Effects & Auras
        CosmeticCatalog.a(CosmeticDefinition.a("effect_spheres", "cosmetics.effect.spheres", "cosmetics/icons/effect_spheres.png", CosmeticEffectType.dl));
        CosmeticCatalog.a(CosmeticDefinition.a("effect_fire_aura", "cosmetics.effect.fire", "cosmetics/icons/effect_spheres.png", CosmeticEffectType.dj));
        CosmeticCatalog.a(CosmeticDefinition.a("effect_frost_aura", "cosmetics.effect.frost", "cosmetics/icons/effect_spheres.png", CosmeticEffectType.dk));
        CosmeticCatalog.a(CosmeticDefinition.a("effect_stars_aura", "cosmetics.effect.stars", "cosmetics/icons/effect_spheres.png", CosmeticEffectType.dm));
    }
}
