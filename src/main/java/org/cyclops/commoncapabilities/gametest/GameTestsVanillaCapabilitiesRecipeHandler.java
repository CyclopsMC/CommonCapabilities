package org.cyclops.commoncapabilities.gametest;

import com.google.common.collect.Sets;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import org.cyclops.commoncapabilities.IngredientComponents;
import org.cyclops.commoncapabilities.Reference;
import org.cyclops.commoncapabilities.api.capability.Capabilities;
import org.cyclops.commoncapabilities.api.capability.itemhandler.ItemMatch;
import org.cyclops.commoncapabilities.api.capability.recipehandler.IRecipeDefinition;
import org.cyclops.commoncapabilities.api.capability.recipehandler.IRecipeHandler;
import org.cyclops.commoncapabilities.api.capability.recipehandler.RecipeDefinition;
import org.cyclops.commoncapabilities.api.ingredient.IMixedIngredients;
import org.cyclops.commoncapabilities.api.ingredient.MixedIngredients;
import org.cyclops.commoncapabilities.api.ingredient.PrototypedIngredient;

import java.util.List;

/**
 * @author rubensworks
 */
@GameTestHolder(Reference.MOD_ID)
@PrefixGameTestTemplate(false)
public class GameTestsVanillaCapabilitiesRecipeHandler {

    public static final String TEMPLATE_EMPTY = "empty10";
    public static final BlockPos POS = BlockPos.ZERO.offset(2, 1, 2);

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapBrewingStand(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.BREWING_STAND);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Input components are incorrect");
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Output components are incorrect");
            helper.assertTrue(recipeHandler.getRecipes().size() >= 279, "Recipe count is less than 279");
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, "Recipe simulation failed for " + recipe);
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapFurnace(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.FURNACE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Input components are incorrect");
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Output components are incorrect");
            helper.assertTrue(recipeHandler.getRecipes().size() >= 70, "Recipe count is less than 70");
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, "Recipe simulation failed for " + recipe);
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapBlastFurnace(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.BLAST_FURNACE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Input components are incorrect");
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Output components are incorrect");
            helper.assertTrue(recipeHandler.getRecipes().size() >= 24, "Recipe count is less than 24");
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, "Recipe simulation failed for " + recipe);
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapSmoker(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.SMOKER);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Input components are incorrect");
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Output components are incorrect");
            helper.assertTrue(recipeHandler.getRecipes().size() >= 9, "Recipe count is less than 9");
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, "Recipe simulation failed for " + recipe);
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCampFire(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CAMPFIRE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Input components are incorrect");
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Output components are incorrect");
            helper.assertTrue(recipeHandler.getRecipes().size() >= 9, "Recipe count is less than 9");
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, "Recipe simulation failed for " + recipe);
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCrafingTable(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CRAFTING_TABLE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Input components are incorrect");
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Output components are incorrect");
            helper.assertTrue(recipeHandler.getRecipes().size() >= 888, "Recipe count is less than 888");
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, "Recipe simulation failed for " + recipe);
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCrafingTableSimulateRecipeDefinitions(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CRAFTING_TABLE);

        helper.succeedIf(() -> {
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);
            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");

            // Validate all recipe definitions like recipe-based crafting automation does
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                IMixedIngredients output = recipeHandler.simulate(recipe);
                helper.assertTrue(output != null && recipe.getOutput().containsAll(output), "Recipe validation failed for " + recipe.getRecipeId());
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCrafingTableSimulateRecipeDefinitionAssembles(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CRAFTING_TABLE);

        helper.succeedIf(() -> {
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);
            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");

            // Validate a recipe definition like recipe-based crafting automation does
            ItemStack expected = new ItemStack(Items.FIREWORK_ROCKET, 3);
            expected.set(DataComponents.FIREWORKS, new Fireworks(1, List.of()));
            IRecipeDefinition recipe = RecipeDefinition.ofIngredients(IngredientComponents.ITEMSTACK, List.of(
                    List.of(new PrototypedIngredient<>(IngredientComponents.ITEMSTACK, new ItemStack(Items.PAPER), ItemMatch.EXACT)),
                    List.of(new PrototypedIngredient<>(IngredientComponents.ITEMSTACK, new ItemStack(Items.GUNPOWDER), ItemMatch.EXACT))
            ), MixedIngredients.ofInstance(IngredientComponents.ITEMSTACK, expected));
            IMixedIngredients output = recipeHandler.simulate(recipe);
            helper.assertTrue(output != null && !output.isEmpty(), "Recipe simulation failed");
            helper.assertTrue(recipe.getOutput().containsAll(output), "Recipe output does not contain the simulated output");
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapCrafingTableSimulateRecipeDefinitionDefaultResult(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.CRAFTING_TABLE);

        helper.succeedIf(() -> {
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);
            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");

            // Recipe definitions with the default result stay valid, without assembling
            ItemStack expected = new ItemStack(Items.FIREWORK_ROCKET);
            IRecipeDefinition recipe = RecipeDefinition.ofIngredients(IngredientComponents.ITEMSTACK, List.of(
                    List.of(new PrototypedIngredient<>(IngredientComponents.ITEMSTACK, new ItemStack(Items.PAPER), ItemMatch.EXACT)),
                    List.of(new PrototypedIngredient<>(IngredientComponents.ITEMSTACK, new ItemStack(Items.GUNPOWDER), ItemMatch.EXACT))
            ), MixedIngredients.ofInstance(IngredientComponents.ITEMSTACK, expected));
            IMixedIngredients output = recipeHandler.simulate(recipe);
            helper.assertTrue(output != null && !output.isEmpty(), "Recipe simulation failed");
            ItemStack actual = output.getInstances(IngredientComponents.ITEMSTACK).getFirst();
            helper.assertTrue(ItemStack.matches(actual, expected), "Simulated output " + actual + " is not " + expected);
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapStoneCutter(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.STONECUTTER);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Input components are incorrect");
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Output components are incorrect");
            helper.assertTrue(recipeHandler.getRecipes().size() >= 250, "Recipe count is less than 250");
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(recipe) != null, "Recipe simulation failed for " + recipe);
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapSmithingTable(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.SMITHING_TABLE);

        helper.succeedIf(() -> {
            // Check if recipe handler capability exists and is valid
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);

            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");
            helper.assertValueEqual(recipeHandler.getRecipeInputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Input components are incorrect");
            helper.assertValueEqual(recipeHandler.getRecipeOutputComponents(), Sets.newHashSet(IngredientComponents.ITEMSTACK), "Output components are incorrect");
            helper.assertTrue(recipeHandler.getRecipes().size() >= 0, "Recipe count is less than 0");
            for (IRecipeDefinition recipe : recipeHandler.getRecipes()) {
                helper.assertTrue(recipeHandler.simulate(MixedIngredients.fromRecipeInput(recipe)) != null, "Recipe simulation failed for " + recipe);
            }
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testBlockRecipeHandlerCapSmithingTableSimulateRecipeDefinitionKeepsComponents(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.SMITHING_TABLE);

        helper.succeedIf(() -> {
            IRecipeHandler recipeHandler = helper.getLevel().getCapability(Capabilities.RecipeHandler.BLOCK, helper.absolutePos(POS), Direction.NORTH);
            helper.assertTrue(recipeHandler != null, "Recipe handler does not exist");

            ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
            sword.set(DataComponents.CUSTOM_NAME, Component.literal("Sword"));
            ItemStack expected = new ItemStack(Items.NETHERITE_SWORD);
            expected.set(DataComponents.CUSTOM_NAME, Component.literal("Sword"));
            IRecipeDefinition recipe = RecipeDefinition.ofIngredients(IngredientComponents.ITEMSTACK, List.of(
                    List.of(new PrototypedIngredient<>(IngredientComponents.ITEMSTACK, new ItemStack(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), ItemMatch.EXACT)),
                    List.of(new PrototypedIngredient<>(IngredientComponents.ITEMSTACK, sword, ItemMatch.EXACT)),
                    List.of(new PrototypedIngredient<>(IngredientComponents.ITEMSTACK, new ItemStack(Items.NETHERITE_INGOT), ItemMatch.EXACT))
            ), MixedIngredients.ofInstance(IngredientComponents.ITEMSTACK, expected));
            IMixedIngredients output = recipeHandler.simulate(recipe);
            helper.assertTrue(output != null && !output.isEmpty(), "Recipe simulation failed");
            helper.assertTrue(recipe.getOutput().containsAll(output), "Recipe output does not contain the simulated output");
        });
    }

}
