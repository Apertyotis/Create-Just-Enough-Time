package net.apertyotis.createjustenoughtime.mixin.create;

import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.DeployingCategory;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.util.RecipeCalculator;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;

import javax.annotation.ParametersAreNonnullByDefault;

@Mixin(value = DeployingCategory.class, remap = false)
public abstract class DeployingCategoryMixin extends CreateRecipeCategory<DeployerApplicationRecipe> {
    public DeployingCategoryMixin(Info<DeployerApplicationRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<DeployerApplicationRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 74 && mouseX < 102 && mouseY > 1 && mouseY < 65) {
            new RecipeTooltip(RecipeCalculator.getDeployingTime())
                    .withRPM()
                    .withDetailed(Component.translatable("jet.detail.deployer"))
                    .addAll(tooltip);
        }
    }
}