package net.apertyotis.createjustenoughtime.mixin.create;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.compat.jei.category.ItemDrainCategory;
import com.simibubi.create.content.fluids.transfer.EmptyingRecipe;
import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.apertyotis.createjustenoughtime.AllConfig;
import net.apertyotis.createjustenoughtime.util.RecipeTooltip;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

import javax.annotation.ParametersAreNonnullByDefault;
import java.text.DecimalFormat;

@Mixin(value = ItemDrainCategory.class, remap = false)
public abstract class ItemDrainCategoryMixin extends CreateRecipeCategory<EmptyingRecipe> {
    public ItemDrainCategoryMixin(Info<EmptyingRecipe> info) {
        super(info);
    }

    @Override
    @ParametersAreNonnullByDefault
    public void getTooltip(ITooltipBuilder tooltip, EmptyingRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (mouseX > 74 && mouseX < 102 && mouseY > 21 && mouseY < 45) {
            new RecipeTooltip(20)
                    .withDetailed(Component.translatable("jet.detail.item_drain"))
                    .addAll(tooltip);
        }
    }

    // 让分液池能显示产物概率
    @WrapOperation(
            method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lcom/simibubi/create/content/fluids/transfer/EmptyingRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lmezz/jei/api/gui/builder/IRecipeSlotBuilder;addItemStack(Lnet/minecraft/world/item/ItemStack;)Lmezz/jei/api/gui/builder/IIngredientAcceptor;"
            )
    )
    private IIngredientAcceptor<IRecipeSlotBuilder> attachChanceTooltip(
            IRecipeSlotBuilder instance, ItemStack itemStack,
            Operation<IRecipeSlotBuilder> original,
            @Local(argsOnly = true) EmptyingRecipe recipe)
    {
        if (!AllConfig.display_chance_for_item_drain || recipe.getRollableResults().isEmpty())
            return original.call(instance, itemStack);
        return original.call(instance, itemStack).addRichTooltipCallback((view, tooltip) -> {
            float chance = recipe.getRollableResults().get(0).getChance();
            if (chance != 1) {
                DecimalFormat df = new DecimalFormat("0.####");
                String chanceString = df.format(chance * 100);
                tooltip.add(Component.translatable("create.recipe.processing.chance", chanceString)
                        .withStyle(ChatFormatting.GOLD));
            }
        });
    }

    // 让分液池显示概率产物的槽位背景
    @WrapOperation(
            method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lcom/simibubi/create/content/fluids/transfer/EmptyingRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lmezz/jei/api/gui/builder/IRecipeSlotBuilder;setBackground(Lmezz/jei/api/gui/drawable/IDrawable;II)Lmezz/jei/api/gui/builder/IRecipeSlotBuilder;"
            ),
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/fluids/transfer/EmptyingRecipe;getResultingFluid()Lnet/minecraftforge/fluids/FluidStack;")
            )
    )
    private IRecipeSlotBuilder redirectSetBackground(
            IRecipeSlotBuilder instance,
            IDrawable iDrawable,
            int x, int y,
            Operation<IRecipeSlotBuilder> original,
            @Local(argsOnly = true) EmptyingRecipe recipe)
    {
        if (!AllConfig.display_chance_for_item_drain || recipe.getRollableResults().isEmpty())
            return original.call(instance, iDrawable, x, y);

        return instance.setBackground(getRenderedSlot(recipe.getRollableResults().get(0)), x, y);
    }
}
