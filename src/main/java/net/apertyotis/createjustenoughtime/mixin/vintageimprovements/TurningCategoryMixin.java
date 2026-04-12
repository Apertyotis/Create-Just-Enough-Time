package net.apertyotis.createjustenoughtime.mixin.vintageimprovements;

import com.negodya1.vintageimprovements.compat.jei.category.TurningCategory;
import com.negodya1.vintageimprovements.content.kinetics.lathe.TurningRecipe;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = TurningCategory.class, remap = false)
public abstract class TurningCategoryMixin extends CreateRecipeCategory<TurningRecipe> {

    public TurningCategoryMixin(Info<TurningRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<TurningRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 54 && mouseX < 97 && mouseY > 24 && mouseY < 65) {
            int raw = recipe.value().getProcessingDuration();
            if (raw <= 0)
                raw = 200;
            new RecipeTooltip((int) Math.ceil(raw / 2f))
                    .withRPM()
                    .withDelay(1)
                    .withRawTime(raw)
                    .addAll(tooltip);
        }
    }
}
