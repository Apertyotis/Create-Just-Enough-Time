package net.apertyotis.createjustenoughtime.mixin.createaddition;

import com.mrh0.createaddition.compat.jei.CARecipeCategory;
import com.mrh0.createaddition.compat.jei.ChargingCategory;
import com.mrh0.createaddition.config.CommonConfig;
import com.mrh0.createaddition.recipe.charging.ChargingRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = ChargingCategory.class, remap = false)
public abstract class ChargingCategoryMixin extends CARecipeCategory<ChargingRecipe> {

    public ChargingCategoryMixin(Info<ChargingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<ChargingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 84 && mouseX < 126 && mouseY > 7 && mouseY < 45) {
            int total = recipe.value().getEnergy();
            int rate = Math.min(recipe.value().getMaxChargeRate(), CommonConfig.TESLA_COIL_RECIPE_CHARGE_RATE.get());
            new RecipeTooltip((int) Math.ceil((float) total / rate))
                    .withDelay(2)
                    .withDetailed(Component.translatable("jet.detail.tesla_coil", total, rate))
                    .addAll(tooltip);
        }
    }
}
