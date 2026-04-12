package net.apertyotis.createjustenoughtime.mixin.createbigcannons;

import com.simibubi.create.compat.jei.category.BasinCategory;
import com.simibubi.create.content.processing.basin.BasinRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;
import rbasamoyai.createbigcannons.compat.jei.MeltingCategory;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = MeltingCategory.class, remap = false)
public abstract class MeltingCategoryMixin extends BasinCategory {

    public MeltingCategoryMixin(Info<BasinRecipe> info, boolean needsHeating) {
        super(info, needsHeating);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<BasinRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 90 && mouseX < 121 && mouseY > 39 && mouseY < 75) {
            int raw = recipe.value().getProcessingDuration();
            new RecipeTooltip(raw)
                    .withDelay(1)
                    .addAll(tooltip);
        }
    }
}
