package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.BasinCategory;
import com.simibubi.create.compat.jei.category.MixingCategory;
import com.simibubi.create.content.processing.basin.BasinRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = MixingCategory.class, remap = false)
public abstract class MixingCategoryMixin extends BasinCategory {
    public MixingCategoryMixin(Info<BasinRecipe> info, boolean needsHeating) {
        super(info, needsHeating);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<BasinRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 90 && mouseX < 120 && mouseY > 9 && mouseY < 76) {
            int raw = recipe.value().getProcessingDuration();
            if (raw == 0)
                raw = 100;
            new RecipeTooltip(RecipeCalculator.getMixingTime(raw))
                    .withRPM()
                    .withRawTime(raw)
                    .withDelay(1)
                    .withDetailed(Component.translatable("jet.detail.mixer"))
                    .addAll(tooltip);
        }
    }
}