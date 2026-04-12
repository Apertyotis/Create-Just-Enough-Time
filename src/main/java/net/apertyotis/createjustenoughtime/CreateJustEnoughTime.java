package net.apertyotis.createjustenoughtime;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

@Mod(CreateJustEnoughTime.MOD_ID)
public class CreateJustEnoughTime {

    public static final String MOD_ID = "createjustenoughtime";

    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateJustEnoughTime(IEventBus modEventBus, ModContainer modContainer) {
        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.CLIENT, AllConfig.CLIENT_SPEC);
    }
}
