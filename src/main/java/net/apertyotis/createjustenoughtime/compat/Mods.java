package net.apertyotis.createjustenoughtime.compat;

import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.moddiscovery.ModInfo;
import org.apache.maven.artifact.versioning.InvalidVersionSpecificationException;
import org.apache.maven.artifact.versioning.VersionRange;

import java.util.*;
import java.util.function.Supplier;

public enum Mods {
    CreateAndesiteAbound("[0.0.1,1.0)"),
    Create("[0.5.1,6.0.10]",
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
    Create051("Create051", "Create", "[0.5.1,0.5.2)",
            List.of("CreateRecipeCategoryMixin")),
    Create600("Create600", "Create", "[6.0.0,6.0.10]",
            List.of("CreateRecipeCategoryMixin")),
    CreateAddition("[1.2.3,)",
            "ChargingCategoryMixin",
            "LiquidBurningCategoryMixin",
            "RollingMillCategoryMixin"),
    CreateDieselGenerators("[0.0.1,)",
            "BasinFermentingCategoryMixin",
            "DistillationCategoryMixin"),
    CreateDieselGenerators12("CreateDieselGenerators12", "CreateDieselGenerators", "[1.20.1-1.2i]",
            List.of("DistillationCategoryMixin")),
    CreateDieselGenerators13("CreateDieselGenerators13", "CreateDieselGenerators", "[1.20.1-1.3,)",
            List.of("DistillationCategoryMixin")),
    VintageImprovements("[0.3.6.0,)",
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
    CreateLoveAndWar("[0.4.1,)",
            "LAWCompatJEIMixin",
            "DrawingCategoryMixin",
            "StampingCategoryMixin",
            "FractionalDistillationCategoryMixin"),
    CreateBigCannons("[5.8.2,)",
            "MeltingCategoryMixin"),
    Ratatouille("[1.3.8,)");

    private String path;
    private String id;
    private String version;
    private List<String> mixins;
    private List<String> blacklist;

    private Boolean loaded = null;

    private static Map<String, ModInfo> modInfoMap = null;

    Mods(String version, String... mixins) {
        init(name(), name(), version, Arrays.asList(mixins), List.of());
    }

    Mods(String path, String id, String version, List<String> mixins) {
        init(path, id, version, mixins, List.of());
    }

    Mods(String path, String id, String version, List<String> mixins, List<String> blacklist) {
        init(path, id, version, mixins, blacklist);
    }

    private void init(String path, String id, String version, List<String> mixins, List<String> blacklist) {
        this.path = path.toLowerCase(Locale.ROOT);
        this.id = id.toLowerCase(Locale.ROOT);
        this.version = version;
        this.mixins = mixins;
        this.blacklist = blacklist;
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

    public List<String> getMixins() {
        return mixins;
    }

    public List<String> getBlacklist() {
        return blacklist;
    }
}
