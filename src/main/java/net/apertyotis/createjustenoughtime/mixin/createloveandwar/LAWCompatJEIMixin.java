package net.apertyotis.createjustenoughtime.mixin.createloveandwar;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.compat.jei.category.CreateRecipeCategory;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import net.apertyotis.createjustenoughtime.AllConfig;
import net.minecraft.world.level.ItemLike;
import net.pttheta.loveandwar.blocks.LAWBlocks;
import net.pttheta.loveandwar.compat.jei.DrawingCategory;
import net.pttheta.loveandwar.compat.jei.FractionalDistillationCategory;
import net.pttheta.loveandwar.compat.jei.LAWCompatJEI;
import net.pttheta.loveandwar.compat.jei.StampingCategory;
import net.pttheta.loveandwar.item.ModItems;
import net.pttheta.loveandwar.recipe.ModRecipes;
import net.pttheta.loveandwar.recipe.RecipeRegister;
import net.pttheta.loveandwar.recipe.drawing.DrawingRecipe;
import net.pttheta.loveandwar.recipe.petrochemical.FractionalDistillationRecipe;
import net.pttheta.loveandwar.recipe.stamping.StampingRecipe;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Supplier;

@Mixin(value = LAWCompatJEI.class, remap = false)
public abstract class LAWCompatJEIMixin implements IModPlugin {

    @Shadow
    @Final
    List<CreateRecipeCategory<?>> ALL;

    // 修复两种冲压机 JEI 大小错误和关联物品错误
    @Inject(method = "registerCategories", at = @At("HEAD"), cancellable = true)
    private void redirectRegisterCategories(IRecipeCategoryRegistration registration, CallbackInfo ci) {
        if (!AllConfig.fix_love_and_war_jei)
            return;
        ALL.clear();
        try {
            Method getBuilder = LAWCompatJEI.class.getDeclaredMethod("builder", Class.class);
            Object builder = getBuilder.invoke(this, DrawingRecipe.class);
            Class<?> builderClass = builder.getClass();
            Method addTypedRecipes = builderClass.getDeclaredMethod("addTypedRecipes", Supplier.class);
            Method catalyst = builderClass.getDeclaredMethod("catalyst", Supplier.class);
            Method itemIcon = builderClass.getDeclaredMethod("itemIcon", ItemLike.class);
            Method emptyBackground = builderClass.getDeclaredMethod("emptyBackground", int.class, int.class);
            Method build = builderClass.getDeclaredMethod("build", String.class, CreateRecipeCategory.Factory.class);

            addTypedRecipes.invoke(builder, ModRecipes.DRAWING_TYPE);
            catalyst.invoke(builder, LAWBlocks.DRAWING_PRESS);
            itemIcon.invoke(builder, LAWBlocks.DRAWING_PRESS.get());
            emptyBackground.invoke(builder, 177, 70);
            ALL.add((CreateRecipeCategory<?>) build
                    .invoke(builder, "drawing", (CreateRecipeCategory.Factory<DrawingRecipe>) DrawingCategory::new));

            builder = getBuilder.invoke(this, StampingRecipe.class);
            addTypedRecipes.invoke(builder, ModRecipes.STAMPING_TYPE);
            catalyst.invoke(builder, LAWBlocks.STAMPING_PRESS);
            itemIcon.invoke(builder, LAWBlocks.STAMPING_PRESS.get());
            emptyBackground.invoke(builder, 177, 70);
            ALL.add((CreateRecipeCategory<?>) build
                    .invoke(builder, "stamping", (CreateRecipeCategory.Factory<StampingRecipe>) StampingCategory::new));

            builder = getBuilder.invoke(this, FractionalDistillationRecipe.class);
            builderClass.getDeclaredMethod("addTypedRecipes", IRecipeTypeInfo.class)
                    .invoke(builder, RecipeRegister.FRACTIONAL_DISTILLATION);
            catalyst.invoke(builder, AllBlocks.FLUID_TANK);
            catalyst.invoke(builder, ModItems.THERMOSTAT);
            builderClass.getDeclaredMethod("doubleItemIcon", ItemLike.class, ItemLike.class)
                    .invoke(builder, AllBlocks.FLUID_TANK.get(), ModItems.THERMOSTAT.get());
            emptyBackground.invoke(builder, 177, 200);
            ALL.add((CreateRecipeCategory<?>) build
                    .invoke(builder, "fractional_distillation", (CreateRecipeCategory.Factory<FractionalDistillationRecipe>) FractionalDistillationCategory::new));
        } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException ignored) {
            ALL.clear();
            return;
        }

        ALL.forEach(registration::addRecipeCategories);
        ci.cancel();
    }

    // 修复不注册关联物品的问题
    @Override
    public void registerRecipeCatalysts(@NotNull IRecipeCatalystRegistration registration) {
        if (!AllConfig.fix_love_and_war_jei)
            return;
        ALL.forEach(c -> c.registerCatalysts(registration));
    }
}
