package net.apertyotis.createjustenoughtime.mixin.createloveandwar;

import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.pttheta.loveandwar.compat.jei.LAWRecipeCategory;
import net.pttheta.loveandwar.compat.jei.StampingCategory;
import net.pttheta.loveandwar.recipe.stamping.StampingRecipe;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = StampingCategory.class, remap = false)
public abstract class StampingCategoryMixin extends LAWRecipeCategory<StampingRecipe> {

    public StampingCategoryMixin(Info<StampingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, StampingRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 70 && mouseX < 103 && mouseY > -1 && mouseY < 48) {
            new RecipeTooltip(RecipeCalculator.getPressingTime())
                    .withRPM()
                    .withDelay(1)
                    .addAll(tooltip);
        }
    }
}