package net.apertyotis.createjustenoughtime.util;

import com.simibubi.create.infrastructure.config.AllConfigs;
import net.apertyotis.createjustenoughtime.compat.Mods;
import net.apertyotis.createjustenoughtime.compat.create051.maxRotationSpeed;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

public class RecipeCalculator {
    public static int getMaxSpeed() {
        if (Mods.Create051.isLoaded())
            return maxRotationSpeed.get();
        if (Mods.Create600.isLoaded())
            return AllConfigs.server().kinetics.maxRotationSpeed.get();
        return 256;
    }

    public static int findBulkSize(Recipe<?> recipe) {
        for (Ingredient ingredient: recipe.getIngredients()) {
            for (ItemStack stack: ingredient.getItems()) {
                return stack.getMaxStackSize();
            }
        }
        return 64;
    }

    public static int getSawingTime(int raw) {
        float speed = Mth.clamp(getMaxSpeed() / 24, 1, 128);
        return Math.max((int) Math.ceil((raw - 5) / speed), 0) + 2;
    }

    public static int getCrushingTime(int raw, int stackSize) {
        float speed = Mth.clamp(getMaxSpeed() * 4f / 50f / Mth.log2(stackSize), .25f, 20);
        return Math.max((int) Math.ceil((raw - 20) / speed), 1);
    }

    public static int getDeployingTime() {
        float speed = Mth.clamp(Math.abs(getMaxSpeed() * 2), 8, 512);
        return 2 * ((int) Math.ceil(1000 / speed)) + ((int) Math.ceil(500 / speed)) + 1;
    }

    public static int getMillingTime(int raw) {
        float speed = Mth.clamp((int) Math.abs(getMaxSpeed() / 16f), 1, 512);
        return (int) Math.ceil(raw / speed);
    }

    public static int getMixingTime(int raw) {
        return Mth.clamp((Mth.log2((int) (512f / getMaxSpeed()))) * Mth.ceil(raw / 100f * 15) + 1, 1, 512);
    }

    public static int getPressingTime() {
        int speed = (int) Mth.lerp(Mth.clamp(getMaxSpeed() / 512f, 0, 1), 1, 60);
        return 2 * ((int) Math.ceil(120f / speed)) + 2;
    }

    public static int getRollingMillTime(int raw) {
        return getMillingTime(raw);
    }

    public static int getCentrifugationTime(int raw) {
        return getMillingTime(raw);
    }

    public static int getCoilingTime(int raw) {
        return getSawingTime(raw);
    }

    public static int getPolishingTime(int raw) {
        return getSawingTime(raw);
    }

    public static int getVibratingTime(int raw) {
        return getMillingTime(raw);
    }

    public static int getVacuumTime(int raw) {
        return getMixingTime(raw);
    }
}
