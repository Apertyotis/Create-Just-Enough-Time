package net.apertyotis.createjustenoughtime.compat.createaddition;


import com.mrh0.createaddition.recipe.liquid_burning.LiquidBurningRecipe;
import com.simibubi.create.foundation.recipe.RecipeFinder;
import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LiquidBurningSuperHeat {
    private static List<ItemStack> buckets;

    private static List<ItemStack> getBuckets() {
        if (buckets == null) {
            buckets = new ArrayList<>();
            Set<Item> items = new HashSet<>();
            Level level = Minecraft.getInstance().level;
            if (level == null)
                return buckets;
            RecipeFinder.get(null, level, recipe -> {
                if (recipe.value() instanceof LiquidBurningRecipe burningRecipe) {
                    return burningRecipe.isSuperheated();
                }
                return false;
            }).forEach(recipe -> {
                for (FluidStack stack: ((LiquidBurningRecipe) recipe.value()).getFluidInput().getFluids()) {
                    if (stack != null)
                        items.add(stack.getFluid().getBucket());
                }
            });
            for (Item item: items) {
                buckets.add(new ItemStack(item));
            }
        }
        return buckets;
    }

    public static IIngredientAcceptor<IRecipeSlotBuilder> appendSuperHeatCatalyst(IRecipeSlotBuilder builder, ItemStack stack) {
        List<ItemStack> liquidCatalysts = getBuckets();
        if (liquidCatalysts.isEmpty()) {
            return builder.addItemStack(stack);
        } else {
            List<ItemStack> superHeatCatalysts = new ArrayList<>();
            superHeatCatalysts.add(stack);
            superHeatCatalysts.addAll(liquidCatalysts);
            return builder.addItemStacks(superHeatCatalysts);
        }
    }
}
