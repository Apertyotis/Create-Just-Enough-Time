package net.apertyotis.createjustenoughtime;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import org.apache.commons.lang3.tuple.Pair;

@Mod.EventBusSubscriber(modid = CreateJustEnoughTime.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class AllConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final Client CLIENT;
    public static final ForgeConfigSpec CLIENT_SPEC;

    static {
        // 构造配置
        Pair<Client, ForgeConfigSpec> pair = BUILDER.configure(Client::new);
        CLIENT = pair.getLeft();
        CLIENT_SPEC = pair.getRight();
    }

    // client 配置定义
    public static class Client {
        public final ForgeConfigSpec.BooleanValue DISPLAY_PRECISE_CHANCE;
        public final ForgeConfigSpec.BooleanValue DISPLAY_ALL_ASSEMBLY_RESULTS;
        public final ForgeConfigSpec.BooleanValue DISPLAY_CHANCE_FOR_ITEM_DRAIN;
        public final ForgeConfigSpec.BooleanValue DISPLAY_SUPER_HEATING_FUEL;
        public final ForgeConfigSpec.BooleanValue FIX_LOVE_AND_WAR_JEI;

        Client(ForgeConfigSpec.Builder builder) {
            // 其他 JEI 调整
            builder.comment("Misc").push("misc");
            DISPLAY_PRECISE_CHANCE = builder
                    .comment("Processing outputs display detailed probabilities, accurate to four decimal places")
                    .define("display_precise_chance", true);
            DISPLAY_ALL_ASSEMBLY_RESULTS = builder
                    .comment("Display all outputs of sequenced assembly, rather than \"Random salvage\"")
                    .define("display_all_assembly_results", true);
            DISPLAY_CHANCE_FOR_ITEM_DRAIN = builder
                    .comment("Fix the issue where item drain does not display the probability of output")
                    .define("display_chance_for_item_drain", true);
            DISPLAY_SUPER_HEATING_FUEL = builder
                    .comment("If Create Craft&Addition is installed, a list of items available for super heating will display, including Blaze Cake and Fuel Bucket")
                    .comment("Unlike the original Create, which only displays Blaze Cake")
                    .define("display_super_heating_fuel", true);
            FIX_LOVE_AND_WAR_JEI = builder
                    .comment("Fix various JEI display errors in Create: Love & War")
                    .define("fix_love_and_war_jei", true);
            builder.pop();
        }
    }

    // 缓存配置值
    public static boolean display_precise_chance;
    public static boolean display_all_assembly_results;
    public static boolean display_chance_for_item_drain;
    public static boolean display_super_heating_fuel;
    public static boolean fix_love_and_war_jei;

    // 重载配置时，更新缓存
    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() != CLIENT_SPEC)
            return;

        display_precise_chance = CLIENT.DISPLAY_PRECISE_CHANCE.get();
        display_all_assembly_results = CLIENT.DISPLAY_ALL_ASSEMBLY_RESULTS.get();
        display_chance_for_item_drain = CLIENT.DISPLAY_CHANCE_FOR_ITEM_DRAIN.get();
        display_super_heating_fuel = CLIENT.DISPLAY_SUPER_HEATING_FUEL.get();
        fix_love_and_war_jei = CLIENT.FIX_LOVE_AND_WAR_JEI.get();
    }
}
