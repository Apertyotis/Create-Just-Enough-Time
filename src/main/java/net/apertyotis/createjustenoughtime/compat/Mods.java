package net.apertyotis.createjustenoughtime.compat;

import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.moddiscovery.ModInfo;
import org.apache.maven.artifact.versioning.InvalidVersionSpecificationException;
import org.apache.maven.artifact.versioning.VersionRange;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public enum Mods {
    CreateAndesiteAbound("CreateAndesiteAbound", "[0.0.1,1.0)"),
    Create("Create", "[0.5.1,6.0.10]",
            "BasinCategoryMixin",
            "BlockCuttingCategoryMixin",
            "CrushingCategoryMixin",
            "DeployingCategoryMixin",
            "ItemDrainCategoryMixin",
            "MillingCategoryMixin",
            "MixingCategoryMixin",
            "PackingCategoryMixin",
            "PressingCategoryMixin",
            "ProcessingViaFanCategoryMixin",
            "SawingCategoryMixin",
            "SequencedAssemblyCategoryMixin",
            "SpoutCategoryMixin"),
    Create051("Create", "[0.5.1,0.5.2)", "CreateRecipeCategoryMixin"),
    Create600("Create", "[6.0.0,6.0.10]", "CreateRecipeCategoryMixin"),
    CreateAddition("CreateAddition", "[1.2.3,)",
            "ChargingCategoryMixin",
            "LiquidBurningCategoryMixin",
            "RollingMillCategoryMixin"),
    CreateDieselGenerators("CreateDieselGenerators", "[0.0.1,)",
            "BasinFermentingCategoryMixin",
            "DistillationCategoryMixin"),
    CreateDieselGenerators12("CreateDieselGenerators", "[1.20.1-1.2i]",
            "DistillationCategoryMixin"),
    CreateDieselGenerators13("CreateDieselGenerators", "[1.20.1-1.3,)",
            "DistillationCategoryMixin"),
    VintageImprovements("VintageImprovements", "[0.3.6.0,)",
            "AutoCurvingCategoryMixin",
            "CentrifugationCategoryMixin",
            "CoilingCategoryMixin",
            "CurvingCategoryMixin",
            "GrinderPolishingCategoryMixin",
            "GrinderSandpaperPolishingCategoryMixin",
            "LeavesVibratingCategoryMixin",
            "PressurizingCategoryMixin",
            "TurningCategoryMixin",
            "UnpackingCategoryMixin",
            "VacuumizingCategoryMixin",
            "VibratingCategoryMixin"),
    CreateLoveAndWar("CreateLoveAndWar", "[0.4.1,)",
            "LAWCompatJEIMixin",
            "DrawingCategoryMixin",
            "StampingCategoryMixin",
            "FractionalDistillationCategoryMixin"),
    CreateBigCannons("CreateBigCannons", "[5.8.2,)",
            "MeltingCategoryMixin"),
    Ratatouille("Ratatouille", "[1.3.8,)");

    private final String path;
    private final String id;
    private final String version;
    private final String[] mixins;

    private Boolean loaded = null;

    private static Map<String, ModInfo> modInfoMap = null;

    Mods(String id, String version, String... mixins) {
        this.path = name().toLowerCase(Locale.ROOT);
        this.id = id.toLowerCase(Locale.ROOT);
        this.version = version;
        this.mixins = mixins;
    }

    // 在 mixin 应用阶段判断 mod 加载信息
    public static ModInfo getModInfo(String id) {
        if (modInfoMap == null) {
            modInfoMap = new HashMap<>();
            for (ModInfo mod: FMLLoader.getLoadingModList().getMods()) {
                modInfoMap.put(mod.getModId(), mod);
            }
        }

        return modInfoMap.get(id);
    }

    public boolean isLoaded() {
        if (loaded != null)
            return loaded;

        loaded = false;
        ModInfo modInfo = getModInfo(id);
        if (modInfo != null) {
            try {
                VersionRange range = VersionRange.createFromVersionSpec(version);
                if (range.containsVersion(modInfo.getVersion())) {
                    loaded = true;
                }
            } catch (InvalidVersionSpecificationException ignored) {
                loaded = false;
            }
        }
        return loaded;
    }

    /**
     * Simple hook to run code if a mod is installed
     * @param toRun will be run only if the mod is loaded
     * @return Optional.empty() if the mod is not loaded, otherwise an Optional of the return value of the given supplier
     */
    public <T> Optional<T> runIfInstalled(Supplier<Supplier<T>> toRun) {
        if (isLoaded())
            return Optional.of(toRun.get().get());
        return Optional.empty();
    }

    public String getPath() {
        return path;
    }

    public String[] getMixins() {
        return mixins;
    }
}
