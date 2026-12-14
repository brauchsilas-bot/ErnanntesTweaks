package de.ernannt.tweaks;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class Config {
    public boolean enabled = true;
    public boolean dropProtection = false;
    public boolean smallTotem = false;
    public boolean smallShield = false;
    public boolean lowFire = false;

    public float heldScale = 1.0f;
    public float droppedScale = 1.0f;
    public float totemPopScale = 1.0f;
    public float fireOffset = 0.3f;

    public Map<String, Float> itemScales = new LinkedHashMap<>();
    public Map<String, String> itemModels = new LinkedHashMap<>();

    public int accent = 0x8B5CF6;
    public float opacity = 0.65f;
    public boolean borders = true;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static Config instance;

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("ernanntestweaks.json");
    }

    public static Config get() {
        if (instance == null) {
            try {
                if (Files.exists(file())) instance = GSON.fromJson(Files.readString(file()), Config.class);
            } catch (Exception e) {
                System.err.println("[ErnanntesTweaks] Config kaputt, nehme Standard: " + e);
            }
            if (instance == null) instance = new Config();
        }
        return instance;
    }

    public static void save() {
        try {
            Files.writeString(file(), GSON.toJson(get()));
        } catch (IOException e) {
            System.err.println("[ErnanntesTweaks] Speichern fehlgeschlagen: " + e);
        }
    }

    public static String id(ItemStack stack) {
        return Registries.ITEM.getId(stack.getItem()).toString();
    }

    /** Größe eines Items in der Hand. */
    public float handScale(ItemStack stack) {
        if (!enabled || stack.isEmpty()) return 1.0f;
        String id = id(stack);
        float scale = heldScale * itemScales.getOrDefault(id, 1.0f);
        if (smallTotem && id.equals("minecraft:totem_of_undying")) scale *= 0.5f;
        if (smallShield && id.equals("minecraft:shield")) scale *= 0.55f;
        return scale;
    }
}
