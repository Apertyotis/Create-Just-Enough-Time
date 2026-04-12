package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.MillingCategory;
import com.simibubi.create.content.kinetics.crusher.AbstractCrushingRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = MillingCategory.class, remap = false)
public abstract class MillingCategoryMixin extends CreateRecipeCategory<AbstractCrushingRecipe> {
    public MillingCategoryMixin(Info<AbstractCrushingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<AbstractCrushingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 42 && mouseX < 71 && mouseY > 18 && mouseY < 50) {
            int raw = recipe.value().getProcessingDuration();
            if (raw == 0)
                raw = 100;
            new RecipeTooltip(RecipeCalculator.getMillingTime(raw))
                    .withRPM()
                    .withRawTime(raw)
                    .withDelay(1)
                    .addAll(tooltip);
        }
    }
}