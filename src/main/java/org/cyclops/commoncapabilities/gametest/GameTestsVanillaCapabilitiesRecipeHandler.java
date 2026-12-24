package org.cyclops.commoncapabilities.gametest;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.crafting.CompoundIngredient;
import net.neoforged.neoforge.common.crafting.DataComponentIngredient;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import org.cyclops.commoncapabilities.IngredientComponents;
import org.cyclops.commoncapabilities.api.capability.Capabilities;
import org.cyclops.commoncapabilities.api.capability.itemhandler.ItemMatch;
import org.cyclops.commoncapabilities.api.capability.recipehandler.IRecipeDefinition;
import org.cyclops.commoncapabilities.api.capability.recipehandler.IRecipeHandler;
import org.cyclops.commoncapabilities.api.capability.recipehandler.RecipeHandlerHelpers;
import org.cyclops.commoncapabilities.api.ingredient.IMixedIngredients;
import org.cyclops.commoncapabilities.api.ingredient.IPrototypedIngredient;
import org.cyclops.commoncapabilities.api.ingredient.MixedIngredients;
import org.cyclops.cyclopscore.gametest.GameTest;

import java.util.List;

/**
 * @author rubensworks
 */
public class GameTestsVanillaCapabilitiesRecipeHandler {

    public static final String TEMPLATE_EMPTY = "commoncapabilities:empty10";
    public static final BlockPos POS = BlockPos.ZERO.offset(2, 1, 2);

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapBrewingStand(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.BREWING_STAND);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, Component.literal("Recipe handler does not exist"));
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Input components are incorrect"));
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Output components are incorrect"));
            helper.assertTrue(recipeHandler.getRecipes().size() >= 279, Component.literal("Recipe count is less than 279"));
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, Component.literal("Recipe simulation failed for " + recipe));
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapFurnace(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.FURNACE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, Component.literal("Recipe handler does not exist"));
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Input components are incorrect"));
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Output components are incorrect"));
            helper.assertTrue(recipeHandler.getRecipes().size() >= 70, Component.literal("Recipe count is less than 70"));
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, Component.literal("Recipe simulation failed for " + recipe));
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapBlastFurnace(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.BLAST_FURNACE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, Component.literal("Recipe handler does not exist"));
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Input components are incorrect"));
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Output components are incorrect"));
            helper.assertTrue(recipeHandler.getRecipes().size() >= 24, Component.literal("Recipe count is less than 24"));
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, Component.literal("Recipe simulation failed for " + recipe));
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapSmoker(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.SMOKER);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, Component.literal("Recipe handler does not exist"));
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Input components are incorrect"));
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Output components are incorrect"));
            helper.assertTrue(recipeHandler.getRecipes().size() >= 9, Component.literal("Recipe count is less than 9"));
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, Component.literal("Recipe simulation failed for " + recipe));
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCampFire(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CAMPFIRE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, Component.literal("Recipe handler does not exist"));
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Input components are incorrect"));
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Output components are incorrect"));
            helper.assertTrue(recipeHandler.getRecipes().size() >= 9, Component.literal("Recipe count is less than 9"));
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, Component.literal("Recipe simulation failed for " + recipe));
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCrafingTable(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CRAFTING_TABLE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, Component.literal("Recipe handler does not exist"));
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Input components are incorrect"));
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Output components are incorrect"));
            helper.assertTrue(recipeHandler.getRecipes().size() >= 964, Component.literal("Recipe count is less than 964"));
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                IMixedIngredients output = recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe));
                helper.assertTrue(output != null && !output.isEmpty() && recipe.getOutput().containsAll(output), Component.literal("Recipe simulation failed for " + recipe + ", output: " + output));
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCraftingTableOnlySpecialRecipe(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CRAFTING_TABLE);

        helper.succeedIf(() -> {
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            // Only the special firework star recipe matches, which must still be used
            IMixedIngredients input = MixedIngredients.ofInstances(IngredientComponents.ITEMSTACK, List.of(new ItemStack(Items.GUNPOWDER), new ItemStack(Items.DYE.red())));
            helper.assertTrue(recipeHandler.simulate(input) != null, Component.literal("Simulation output is null"));
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapStoneCutter(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.STONECUTTER);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, Component.literal("Recipe handler does not exist"));
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Input components are incorrect"));
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Output components are incorrect"));
            helper.assertTrue(recipeHandler.getRecipes().size() >= 250, Component.literal("Recipe count is less than 250"));
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(recipe) != null, Component.literal("Recipe simulation failed for " + recipe));
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapSmithingTable(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.SMITHING_TABLE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, Component.literal("Recipe handler does not exist"));
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Input components are incorrect"));
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), Component.literal("Output components are incorrect"));
            helper.assertTrue(recipeHandler.getRecipes().size() >= 0, Component.literal("Recipe count is less than 0"));
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, Component.literal("Recipe simulation failed for " + recipe));
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCraftingTableIngredientLists(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CRAFTING_TABLE);

        helper.succeedIf(() -> {
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            // Ingredient lists in recipe files must keep all their items as alternatives
            assertInputAlternatives(helper, recipeHandler, "minecraft:dye_orange_wool", Items.WOOL.black(), Items.WOOL.white());
            assertInputAlternatives(helper, recipeHandler, "minecraft:torch", Items.COAL, Items.CHARCOAL);
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testRecipeHandlerHelpersCustomIngredients(GameTestHelper helper) {
        ItemStack namedStick = new ItemStack(Items.STICK);
        namedStick.set(DataComponents.CUSTOM_NAME, Component.literal("Wand"));
        Ingredient ingredient = CompoundIngredient.of(Ingredient.of(Items.COAL, Items.CHARCOAL), DataComponentIngredient.of(true, namedStick));

        List<IPrototypedIngredient<ItemStack, Integer>> prototypes = Lists.newArrayList(
                RecipeHandlerHelpers.getPrototypesFromIngredient(ingredient, null).getAlternatives());
        helper.assertValueEqual(prototypes.size(), 3, Component.literal("Prototype count is incorrect"));
        helper.assertValueEqual(prototypes.get(0).getPrototype().getItem(), Items.COAL, Component.literal("First prototype is incorrect"));
        helper.assertValueEqual(prototypes.get(0).getCondition(), ItemMatch.ITEM, Component.literal("First condition is incorrect"));
        helper.assertValueEqual(prototypes.get(1).getPrototype().getItem(), Items.CHARCOAL, Component.literal("Second prototype is incorrect"));
        helper.assertTrue(ItemStack.isSameItemSameComponents(prototypes.get(2).getPrototype(), namedStick), Component.literal("Third prototype is incorrect"));
        helper.assertValueEqual(prototypes.get(2).getCondition(), ItemMatch.ITEM | ItemMatch.DATA, Component.literal("Third condition is incorrect"));

        List<IPrototypedIngredient<ItemStack, Integer>> sizedPrototypes = Lists.newArrayList(
                RecipeHandlerHelpers.getPrototypesFromIngredient(new SizedIngredient(ingredient, 2)).getAlternatives());
        helper.assertValueEqual(sizedPrototypes.size(), 3, Component.literal("Sized prototype count is incorrect"));
        for (IPrototypedIngredient<ItemStack, Integer> prototype : sizedPrototypes) {
            helper.assertValueEqual(prototype.getPrototype().getCount(), 2, Component.literal("Sized prototype amount is incorrect for " + prototype));
        }
        helper.succeed();
    }

    private static void assertInputAlternatives(GameTestHelper helper, IRecipeHandler recipeHandler, String recipeId, Item... expectedItems) {
        IRecipeDefinition recipe = recipeHandler.getRecipes().stream()
                .filter(r -> r.getRecipeId() != null && r.getRecipeId().identifier().toString().equals(recipeId))
                .findFirst()
                .orElse(null);
        helper.assertTrue(recipe != null, Component.literal("Recipe " + recipeId + " does not exist"));
        // Other mods may add alternatives, so only require an input that has at least the expected ones
        List<Item> expected = List.of(expectedItems);
        boolean found = recipe.getInputs(IngredientComponents.ITEMSTACK).stream()
                .anyMatch(input -> input.getAlternatives().stream()
                        .map(prototype -> ((ItemStack) prototype.getPrototype()).getItem())
                        .toList()
                        .containsAll(expected));
        helper.assertTrue(found, Component.literal(recipeId + " has no input with alternatives " + expected));
    }

}
