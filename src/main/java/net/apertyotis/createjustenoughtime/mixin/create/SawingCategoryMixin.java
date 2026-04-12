package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.SawingCategory;
import com.simibubi.create.content.kinetics.saw.CuttingRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = SawingCategory.class, remap = false)
public abstract class SawingCategoryMixin extends CreateRecipeCategory<CuttingRecipe> {
    public SawingCategoryMixin(Info<CuttingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<CuttingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 63 && mouseX < 97 && mouseY > 31 && mouseY < 65) {
            int raw = recipe.value().getProcessingDuration();
            int estimated = RecipeCalculator.getSawingTime(raw);
            int bulkSize = RecipeCalculator.findBulkSize(recipe.value());
            int rawBulk = raw * (int) Math.ceil(bulkSize / 5f);
            int estimatedBulk = RecipeCalculator.getSawingTime(rawBulk);

            new RecipeTooltip(estimated)
                    .withRPM()
                    .withRawTime(raw)
                    .withDelay(1)
                    .withDetailed(Component.translatable("jet.detail.saw", estimatedBulk, bulkSize))
                    .addAll(tooltip);
        }
    }
}