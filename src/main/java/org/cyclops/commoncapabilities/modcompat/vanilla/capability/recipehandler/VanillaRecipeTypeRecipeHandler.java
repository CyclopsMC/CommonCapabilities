package org.cyclops.commoncapabilities.modcompat.vanilla.capability.recipehandler;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import org.apache.commons.lang3.tuple.Pair;
import org.cyclops.commoncapabilities.api.capability.recipehandler.IRecipeDefinition;
import org.cyclops.commoncapabilities.api.capability.recipehandler.IRecipeHandler;
import org.cyclops.commoncapabilities.api.capability.recipehandler.RecipeDefinition;
import org.cyclops.commoncapabilities.api.capability.recipehandler.RecipeHandlerHelpers;
import org.cyclops.commoncapabilities.api.ingredient.IMixedIngredients;
import org.cyclops.commoncapabilities.api.ingredient.IPrototypedIngredient;
import org.cyclops.commoncapabilities.api.ingredient.IngredientComponent;
import org.cyclops.commoncapabilities.api.ingredient.MixedIngredients;
import org.cyclops.cyclopscore.helper.IModHelpers;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Recipe handler capability for recipe types.
 * @author rubensworks
 */
public class VanillaRecipeTypeRecipeHandler<C extends RecipeInput, T extends Recipe<C>> implements IRecipeHandler {

    private static final Set<IngredientComponent<?, ?>> COMPONENTS_INPUT  = Sets.newHashSet(IngredientComponent.ITEMSTACK);
    private static final Set<IngredientComponent<?, ?>> COMPONENTS_OUTPUT = Sets.newHashSet(IngredientComponent.ITEMSTACK);

    public static final AbstractContainerMenu DUMMY_CONTAINTER = new AbstractContainerMenu(MenuType.CRAFTING, 0) {
        @Override
        public ItemStack quickMoveStack(Player p_38941_, int p_38942_) {
            return ItemStack.EMPTY;
        }

        @Override
        public boolean stillValid(Player playerIn) {
            return true;
        }
    };

    private final Supplier<Level> worldSupplier;
    private final RecipeType<T> recipeType;
    private final Predicate<Integer> inputSizePredicate;
    private final Function<CraftingContainer, C> createRecipeInput;
    private final boolean ignoreEmptySlots;
    private final boolean checkOutput;

    public static Map<Pair<RecipeType<?>, ResourceLocation>, Collection<IRecipeDefinition>> CACHED_RECIPES = Maps.newHashMap();

    public VanillaRecipeTypeRecipeHandler(Supplier<Level> worldSupplier, RecipeType<T> recipeType, Predicate<Integer> inputSizePredicate, Function<CraftingContainer, C> createRecipeInput, boolean ignoreEmptySlots, boolean checkOutput) {
        this.worldSupplier = worldSupplier;
        this.recipeType = recipeType;
        this.inputSizePredicate = inputSizePredicate;
        this.createRecipeInput = createRecipeInput;
        this.ignoreEmptySlots = ignoreEmptySlots;
        this.checkOutput = checkOutput;
    }

    @Override
    public Set<IngredientComponent<?, ?>> getRecipeInputComponents() {
        return COMPONENTS_INPUT;
    }

    @Override
    public Set<IngredientComponent<?, ?>> getRecipeOutputComponents() {
        return COMPONENTS_OUTPUT;
    }

    @Override
    public boolean isValidSizeInput(IngredientComponent component, int size) {
        return component == IngredientComponent.ITEMSTACK && this.inputSizePredicate.test(size);
    }

    /**
     * A heuristical method for converting an ingredient to a list of prototyped ingredients.
     * @param ingredient An ingredient.
     * @return A list of prototyped ingredients.
     */
    @Deprecated // See RecipeHandlerHelpers TODO: rm in next major
    public static List<IPrototypedIngredient<ItemStack, Integer>> getPrototypesFromIngredient(Ingredient ingredient) {
        return RecipeHandlerHelpers.getPrototypesFromIngredient(ingredient);
    }

    @Deprecated // See RecipeHandlerHelpers TODO: rm in next major
    public static List<IPrototypedIngredient<ItemStack, Integer>> getPrototypesFromIngredient(SizedIngredient ingredient) {
        return RecipeHandlerHelpers.getPrototypesFromIngredient(ingredient);
    }

    @Deprecated // See RecipeHandlerHelpers TODO: rm in next major
    @Nullable
    public static <C extends RecipeInput, T extends Recipe<C>> RecipeDefinition recipeToRecipeDefinition(ResourceLocation recipeId, T recipe, HolderLookup.Provider lookupProvider) {
        return RecipeHandlerHelpers.recipeToRecipeDefinition(recipeId, recipe, lookupProvider);
    }

    @Deprecated // See RecipeHandlerHelpers TODO: rm in next major
    protected static <C extends RecipeInput, T extends Recipe<C>> List<IPrototypedIngredient<ItemStack, Integer>> getRecipeInputPrototypes(T recipe, int index) {
        return RecipeHandlerHelpers.getRecipeInputPrototypes(recipe, index);
    }

    @Override
    public Collection<IRecipeDefinition> getRecipes() {
        Pair<RecipeType<?>, ResourceLocation> cacheKey = Pair.of(recipeType, worldSupplier.get().dimension().location());
        Collection<IRecipeDefinition> cached = CACHED_RECIPES.get(cacheKey);
        if (cached == null) {
            cached = worldSupplier.get().getRecipeManager().getRecipes().stream()
                    .filter(holder -> holder.value().getType() == recipeType && !holder.value().isSpecial())
                    .map(recipe -> VanillaRecipeTypeRecipeHandler.recipeToRecipeDefinition(recipe.id(), recipe.value(), this.worldSupplier.get().registryAccess()))
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            CACHED_RECIPES.put(cacheKey, cached);
        }
        return cached;
    }

    @Nullable
    @Override
    public IMixedIngredients simulate(IMixedIngredients input) {
        // Get inputs
        C recipeInput = this.createNewRecipeInput(input);
        if (recipeInput == null) {
            return null;
        }

        // Find recipe by checking input
        T recipe = this.findRecipe(recipeInput);
        if (recipe == null) {
            return null;
        }

        return MixedIngredients.ofInstance(IngredientComponent.ITEMSTACK, recipe.getResultItem(this.worldSupplier.get().registryAccess()));
    }

    @Nullable
    @Override
    public @org.jetbrains.annotations.Nullable IMixedIngredients simulate(IRecipeDefinition recipe) {
        MixedIngredients input = MixedIngredients.fromRecipeInput(recipe);

        // Not only check the input, but also the output if needed.
        if (this.checkOutput) {
            // Get inputs
            C recipeInput = this.createNewRecipeInput(input);
            if (recipeInput == null) {
                return null;
            }

            // Get expected output
            IMixedIngredients output = recipe.getOutput();
            List<ItemStack> recipeOutputs = output.getInstances(IngredientComponent.ITEMSTACK);
            if (output.getComponents().size() != 1 || recipeOutputs.size() != 1) {
                return null;
            }
            ItemStack recipeOutput = recipeOutputs.getFirst();
            Level level = worldSupplier.get();

            // Find recipe with input AND output
            return IModHelpers.get().getCraftingHelpers().findRecipes(level, recipeType)
                    .stream()
                    .filter(recipeHolder ->
                            recipeHolder.value().matches(recipeInput, level) &&
                                    ItemStack.isSameItemSameComponents(recipeHolder.value().getResultItem(level.registryAccess()), recipeOutput))
                    .findFirst()
                    .map(recipeHolder -> MixedIngredients.ofInstance(IngredientComponent.ITEMSTACK, recipeHolder.value().getResultItem(this.worldSupplier.get().registryAccess())))
                    .orElse(null);
        }

        // Get inputs
        C recipeInput = this.createNewRecipeInput(input);
        if (recipeInput == null) {
            return null;
        }

        // Find recipe by checking input
        T recipeFound = this.findRecipe(recipeInput);
        if (recipeFound == null) {
            return null;
        }

        // Recipes whose result depends on their input, such as combination recipes, only produce the expected output when assembled.
        // Only assemble if needed, since some recipes have side effects in assemble, such as generating unique ids.
        Level level = worldSupplier.get();
        IMixedIngredients output = MixedIngredients.ofInstance(IngredientComponent.ITEMSTACK, recipeFound.getResultItem(level.registryAccess()));
        if (!recipe.getOutput().containsAll(output)) {
            output = MixedIngredients.ofInstance(IngredientComponent.ITEMSTACK, recipeFound.assemble(recipeInput, level.registryAccess()));
        }
        return output;
    }

    @Nullable
    protected T findRecipe(C recipeInput) {
        return IModHelpers.get().getCraftingHelpers().findRecipeCached(recipeType, recipeInput, worldSupplier.get(), true)
                .map(RecipeHolder::value)
                .orElse(null);
    }

    @Nullable
    protected C createNewRecipeInput(IMixedIngredients input) {
        // Get inputs
        List<ItemStack> recipeIngredients = input.getInstances(IngredientComponent.ITEMSTACK);
        if (this.ignoreEmptySlots) {
            recipeIngredients = recipeIngredients.stream().filter(itemStack -> !itemStack.isEmpty()).toList();
        }
        if (input.getComponents().size() != 1 || recipeIngredients.isEmpty()) {
            return null;
        }

        // Prepare recipe input object
        CraftingContainer inventoryCrafting = new TransientCraftingContainer(DUMMY_CONTAINTER, 3, 3);
        // Copies, so that recipes that modify their input in assemble can not modify the given ingredients
        for (int i = 0; i < recipeIngredients.size(); i++) {
            inventoryCrafting.setItem(i, recipeIngredients.get(i).copy());
        }
        return this.createRecipeInput.apply(inventoryCrafting);
    }
}
