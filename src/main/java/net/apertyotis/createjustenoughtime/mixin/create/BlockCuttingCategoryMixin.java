package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.BlockCuttingCategory;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = BlockCuttingCategory.class, remap = false)
public abstract class BlockCuttingCategoryMixin extends CreateRecipeCategory<BlockCuttingCategory.CondensedBlockCuttingRecipe> {
    public BlockCuttingCategoryMixin(Info<BlockCuttingCategory.CondensedBlockCuttingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<BlockCuttingCategory.CondensedBlockCuttingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 25 && mouseX < 58 && mouseY > 26 && mouseY < 60) {
            int raw = 50;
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