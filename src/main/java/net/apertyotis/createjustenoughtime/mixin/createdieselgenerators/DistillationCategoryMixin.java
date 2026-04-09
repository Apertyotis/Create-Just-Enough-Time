package net.apertyotis.createjustenoughtime.mixin.createdieselgenerators;

import com.jesz.createdieselgenerators.compat.jei.DistillationCategory;
import com.simibubi.create.content.processing.recipe.ProcessingRecipe;
import com.simibubi.create.foundation.item.SmartInventory;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.apertyotis.createjustenoughtime.compat.Mods;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = DistillationCategory.class, remap = false)
public abstract class DistillationCategoryMixin implements IRecipeCategory<ProcessingRecipe<SmartInventory>> {

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, ProcessingRecipe<SmartInventory> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        int height = recipe.getFluidResults().size() + 1;
        if(mouseX > 90 && mouseX < 121 && mouseY > 161 - 22 * height && mouseY < 169) {
            int raw = recipe.getProcessingDuration();
            int estimated = raw;
            String descKey = "jet.detail.distillation_tank.new";
            if (Mods.CreateDieselGenerators12.isLoaded()) {
                estimated = (int) Math.ceil(raw / 9f);
                descKey = "jet.detail.distillation_tank";
            }
            new RecipeTooltip(estimated)
                    .withRawTime(raw)
                    .withDetailed(Component.translatable(descKey))
                    .addAll(tooltip);
        }
    }
}
