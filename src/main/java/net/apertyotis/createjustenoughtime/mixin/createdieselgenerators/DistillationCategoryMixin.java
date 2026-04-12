package net.apertyotis.createjustenoughtime.mixin.createdieselgenerators;

import com.jesz.createdieselgenerators.compat.jei.DistillationCategory;
import com.jesz.createdieselgenerators.content.distillation.DistillationRecipe;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.AllConfig;
import net.apertyotis.createjustenoughtime.compat.Mods;
import net.apertyotis.createjustenoughtime.compat.createaddition.LiquidBurningSuperHeat;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Optional;

@Mixin(value = DistillationCategory.class, remap = false)
public abstract class DistillationCategoryMixin extends CreateRecipeCategory<DistillationRecipe> {

    public DistillationCategoryMixin(Info<DistillationRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, RecipeHolder<DistillationRecipe> recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        int height = recipe.value().getFluidResults().size() + 1;
        if(mouseX > 90 && mouseX < 121 && mouseY > 161 - 22 * height && mouseY < 169) {
            int raw = recipe.value().getProcessingDuration();
            String descKey = "jet.detail.distillation_tank";

            new RecipeTooltip(raw)
                    .withRawTime(raw)
                    .withDetailed(Component.translatable(descKey))
                    .addAll(tooltip);
        }
    }

    // 存在 Create Craft&Addition 时，添加超级加热燃料到烈焰蛋糕的显示
    @WrapOperation(
            method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lcom/jesz/createdieselgenerators/content/distillation/DistillationRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lmezz/jei/api/gui/builder/IRecipeSlotBuilder;addItemStack(Lnet/minecraft/world/item/ItemStack;)Lmezz/jei/api/gui/builder/IIngredientAcceptor;",
                    ordinal = 1
            )
    )
    private IIngredientAcceptor<IRecipeSlotBuilder> redirectSuperHeatCatalyst(
            IRecipeSlotBuilder builder,
            ItemStack stack,
            Operation<IIngredientAcceptor<IRecipeSlotBuilder>> original
    ) {
        if (!AllConfig.display_super_heating_fuel)
            return original.call(builder, stack);
        Optional<IIngredientAcceptor<IRecipeSlotBuilder>> result = Mods.CreateAddition.runIfInstalled(
                () -> () -> LiquidBurningSuperHeat.appendSuperHeatCatalyst(builder, stack));
        return result.orElseGet(() -> original.call(builder, stack));
    }
}
