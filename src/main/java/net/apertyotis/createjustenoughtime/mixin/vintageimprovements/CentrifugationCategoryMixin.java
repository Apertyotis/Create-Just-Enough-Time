package net.apertyotis.createjustenoughtime.mixin.vintageimprovements;

import com.negodya1.vintageimprovements.compat.jei.category.CentrifugationCategory;
import com.negodya1.vintageimprovements.content.kinetics.centrifuge.CentrifugationRecipe;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = CentrifugationCategory.class, remap = false)
public abstract class CentrifugationCategoryMixin extends CreateRecipeCategory<CentrifugationRecipe> {

    public CentrifugationCategoryMixin(Info<CentrifugationRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<CentrifugationRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 23 && mouseX < 105 && mouseY > 47 && mouseY < 97) {
            int raw = recipe.value().getProcessingDuration();
            if (raw == 0)
                raw = 100;
            new RecipeTooltip(RecipeCalculator.getCentrifugationTime(raw))
                    .withRPM()
                    .withRawTime(raw)
                    .withDelay(1)
                    .addAll(tooltip);
        }
    }
}
