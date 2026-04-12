package net.apertyotis.createjustenoughtime.mixin.vintageimprovements;

import com.negodya1.vintageimprovements.compat.jei.category.CurvingCategory;
import com.negodya1.vintageimprovements.content.kinetics.curving_press.CurvingRecipe;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = CurvingCategory.class, remap = false)
public abstract class CurvingCategoryMixin extends CreateRecipeCategory<CurvingRecipe> {

    public CurvingCategoryMixin(Info<CurvingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<CurvingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 70 && mouseX < 103 && mouseY > -1 && mouseY < 48) {
            new RecipeTooltip(RecipeCalculator.getPressingTime())
                    .withRPM()
                    .withDelay(1)
                    .addAll(tooltip);
        }
    }
}
