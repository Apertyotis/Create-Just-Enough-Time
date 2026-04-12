package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.ProcessingViaFanCategory;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = ProcessingViaFanCategory.class, remap = false)
public abstract class ProcessingViaFanCategoryMixin<T extends Recipe<?>> extends CreateRecipeCategory<T> {
    public ProcessingViaFanCategoryMixin(Info<T> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<T> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 55 && mouseX < 106 && mouseY > 8 && mouseY < 48) {
            new RecipeTooltip(Component.translatable("jet.unit.tick_per_item", 150, 16).getString())
                    .withDetailed(Component.translatable("jet.detail.fan"))
                    .addAll(tooltip);
        }
    }
}
