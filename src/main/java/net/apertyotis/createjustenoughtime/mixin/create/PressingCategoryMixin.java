package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.PressingCategory;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = PressingCategory.class, remap = false)
public abstract class PressingCategoryMixin extends CreateRecipeCategory<PressingRecipe> {
    public PressingCategoryMixin(Info<PressingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<PressingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 70 && mouseX < 103 && mouseY > -1 && mouseY < 48) {
            new RecipeTooltip(RecipeCalculator.getPressingTime())
                    .withRPM()
                    .withDelay(1)
                    .withDetailed(Component.translatable("jet.detail.press"))
                    .addAll(tooltip);
        }
    }
}
