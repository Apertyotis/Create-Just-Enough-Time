package net.apertyotis.createjustenoughtime.mixin.create;


import com.simibubi.create.compat.jei.category.BasinCategory;
import com.simibubi.create.compat.jei.category.PackingCategory;
import com.simibubi.create.content.processing.basin.BasinRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = PackingCategory.class, remap = false)
public abstract class PackingCategoryMixin extends BasinCategory {
    public PackingCategoryMixin(Info<BasinRecipe> info, boolean needsHeating) {
        super(info, needsHeating);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<BasinRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 90 && mouseX < 121 && mouseY > 10 && mouseY < 76) {
            new RecipeTooltip(RecipeCalculator.getPressingTime())
                    .withRPM()
                    .addAll(tooltip);
        }
    }
}
