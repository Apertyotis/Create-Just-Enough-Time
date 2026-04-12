package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.SpoutCategory;
import com.simibubi.create.content.fluids.transfer.FillingRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = SpoutCategory.class, remap = false)
public abstract class SpoutCategoryMixin extends CreateRecipeCategory<FillingRecipe> {
    public SpoutCategoryMixin(Info<FillingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<FillingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 76 && mouseX < 100 && mouseY > 1 && mouseY < 64) {
            new RecipeTooltip(20)
                    .withDelay(1)
                    .addAll(tooltip);
        }
    }
}