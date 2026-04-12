package net.apertyotis.createjustenoughtime.mixin.vintageimprovements;

import com.negodya1.vintageimprovements.compat.jei.category.GrinderSandpaperPolishingCategory;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.content.equipment.sandPaper.SandPaperPolishingRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = GrinderSandpaperPolishingCategory.class, remap = false)
public abstract class GrinderSandpaperPolishingCategoryMixin extends CreateRecipeCategory<SandPaperPolishingRecipe> {

    public GrinderSandpaperPolishingCategoryMixin(Info<SandPaperPolishingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<SandPaperPolishingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 63 && mouseX < 97 && mouseY > 33 && mouseY < 64) {
            int raw = 50;
            int estimated = RecipeCalculator.getPolishingTime(raw);
            int bulkSize = RecipeCalculator.findBulkSize(recipe.value());
            int rawBulk = raw * (int) Math.ceil(bulkSize / 5f);
            int estimatedBulk = RecipeCalculator.getPolishingTime(rawBulk);

            new RecipeTooltip(estimated)
                    .withRPM()
                    .withRawTime(raw)
                    .withDelay(1)
                    .withDetailed(Component.translatable("jet.detail.saw", estimatedBulk, bulkSize))
                    .addAll(tooltip);
        }
    }
}
