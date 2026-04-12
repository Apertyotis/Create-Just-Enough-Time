package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.CrushingCategory;
import com.simibubi.create.content.kinetics.crusher.AbstractCrushingRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = CrushingCategory.class, remap = false)
public abstract class CrushingCategoryMixin extends CreateRecipeCategory<AbstractCrushingRecipe> {
    public CrushingCategoryMixin(Info<AbstractCrushingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<AbstractCrushingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 44 && mouseX < 132 && mouseY > 24 && mouseY < 71) {
            int raw = recipe.value().getProcessingDuration();
            int bulkSize = RecipeCalculator.findBulkSize(recipe.value());
            int estimated = RecipeCalculator.getCrushingTime(raw, bulkSize);
            int destroyTime = RecipeCalculator.getCrushingTime(100, 64);
            new RecipeTooltip(Component.translatable("jet.unit.tick_per_item", estimated, bulkSize).getString())
                    .withRPM()
                    .withRawTime(raw)
                    .withDelay(1)
                    .withDetailed(Component.translatable("jet.detail.crushing_wheel", destroyTime))
                    .addAll(tooltip);
        }
    }
}