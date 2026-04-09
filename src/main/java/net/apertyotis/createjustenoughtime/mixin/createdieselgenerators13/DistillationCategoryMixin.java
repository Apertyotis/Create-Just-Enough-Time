package net.apertyotis.createjustenoughtime.mixin.createdieselgenerators13;

import com.jesz.createdieselgenerators.compat.jei.DistillationCategory;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import net.apertyotis.createjustenoughtime.AllConfig;
import net.apertyotis.createjustenoughtime.compat.Mods;
import net.apertyotis.createjustenoughtime.compat.createaddition.LiquidBurningSuperHeat;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(value = DistillationCategory.class, remap = false)
public abstract class DistillationCategoryMixin {
    // 存在 Create Craft&Addition 时，添加超级加热燃料到烈焰蛋糕的显示
    @SuppressWarnings({"MixinAnnotationTarget", "UnresolvedMixinReference", "RedundantSuppression"})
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
