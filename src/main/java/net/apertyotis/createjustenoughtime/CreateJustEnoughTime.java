package net.apertyotis.createjustenoughtime;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(CreateJustEnoughTime.MOD_ID)
public class CreateJustEnoughTime {
    public static final String MOD_ID = "createjustenoughtime";

    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateJustEnoughTime() {
        MinecraftForge.EVENT_BUS.register(this);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, AllConfig.CLIENT_SPEC);
    }
}