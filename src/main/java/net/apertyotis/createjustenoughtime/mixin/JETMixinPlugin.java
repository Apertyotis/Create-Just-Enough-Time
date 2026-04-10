package net.apertyotis.createjustenoughtime.mixin;

import net.apertyotis.createjustenoughtime.CreateJustEnoughTime;
import net.apertyotis.createjustenoughtime.compat.Mods;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class JETMixinPlugin implements IMixinConfigPlugin {
    private static final String PATH = "net.apertyotis.createjustenoughtime.mixin";
    private static Set<String> enabledMixins = null;

    private static void init() {
        if (enabledMixins != null)
            return;

        enabledMixins = new HashSet<>();
        Set<String> blacklist = new HashSet<>();

        if (Mods.CreateAndesiteAbound.isLoaded()) {
            CreateJustEnoughTime.LOGGER.warn("This mod won't work with Create: Andesite Abound. All features disabled.");
            return;
        }

        for (Mods mod : Mods.values()) {
            if (mod.isLoaded()) {
                for (String mixin: mod.getMixins()) {
                    enabledMixins.add(String.format("%s.%s.%s", PATH, mod.getPath(), mixin));
                }
                for (String disabled: mod.getBlacklist()) {
                    blacklist.add(String.format("%s.%s", PATH, disabled));
                }
            }
        }
        enabledMixins.removeAll(blacklist);

        CreateJustEnoughTime.LOGGER.info("Enabled mixin(s): {}", enabledMixins.toString());
    }

    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        init();
        return enabledMixins.contains(mixinClassName);
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {

    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
