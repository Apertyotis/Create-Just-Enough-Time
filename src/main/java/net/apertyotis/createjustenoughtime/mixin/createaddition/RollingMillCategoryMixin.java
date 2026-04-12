package net.apertyotis.createjustenoughtime.mixin.createaddition;

import com.mrh0.createaddition.compat.jei.CARecipeCategory;
import com.mrh0.createaddition.compat.jei.RollingMillCategory;
import com.mrh0.createaddition.config.CommonConfig;
import com.mrh0.createaddition.recipe.rolling.RollingRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = RollingMillCategory.class, remap = false)
public abstract class RollingMillCategoryMixin extends CARecipeCategory<RollingRecipe> {

    public RollingMillCategoryMixin(Info<RollingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<RollingRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 45 && mouseX < 75 && mouseY > 21 && mouseY < 52) {
            int raw = CommonConfig.ROLLING_MILL_PROCESSING_DURATION.get();
            new RecipeTooltip(RecipeCalculator.getRollingMillTime(raw))
                    .withRPM()
                    .withDelay(1)
                    .withRawTime(raw)
                    .addAll(tooltip);
        }
    }
}
