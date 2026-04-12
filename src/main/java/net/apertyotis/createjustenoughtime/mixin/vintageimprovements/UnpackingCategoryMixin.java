package net.apertyotis.createjustenoughtime.mixin.vintageimprovements;

import com.negodya1.vintageimprovements.compat.jei.category.UnpackingCategory;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = UnpackingCategory.class, remap = false)
public abstract class UnpackingCategoryMixin extends CreateRecipeCategory<CraftingRecipe> {

    public UnpackingCategoryMixin(Info<CraftingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<CraftingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 39 && mouseX < 73 && mouseY > 19 && mouseY < 57) {
            int raw = 100;
            new RecipeTooltip(RecipeCalculator.getVibratingTime(raw))
                    .withRPM()
                    .withDelay(1)
                    .withRawTime(raw)
                    .addAll(tooltip);
        }
    }
}
