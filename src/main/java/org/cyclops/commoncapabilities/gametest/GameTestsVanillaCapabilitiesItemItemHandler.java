package org.cyclops.commoncapabilities.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.VanillaContainerWrapper;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.cyclops.cyclopscore.gametest.GameTest;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author rubensworks
 */
public class GameTestsVanillaCapabilitiesItemItemHandler {

    public static final String TEMPLATE_EMPTY = "commoncapabilities:empty10";
    public static final BlockPos POS = BlockPos.ZERO.offset(2, 1, 2);

    @GameTest(template = TEMPLATE_EMPTY)
    public void testItemItemHandlerCapItemShulkerboxAdd(GameTestHelper helper) {
        // Create shulker box itemstack
        ItemStack itemStack = new ItemStack(Items.SHULKER_BOX);

        // Add item to shulker box
        ResourceHandler<ItemResource> itemHandler = itemStack.getCapability(Capabilities.Item.ITEM, ItemAccess.forStack(itemStack));
        int inserted;
        try (var tx = Transaction.openRoot()) {
            inserted = itemHandler.insert(ItemResource.of(Items.APPLE), 1, tx);
            tx.commit();
        }

        helper.succeedIf(() -> {
            helper.assertTrue(inserted == 1, Component.literal("Remaining of insertion is not empty"));
            helper.assertTrue(itemHandler.getResource(0).getItem() == Items.APPLE, Component.literal("Item was not added"));
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testItemItemHandlerCapItemShulkerboxRemove(GameTestHelper helper) {
        // Create shulker box itemstack
        ItemStack itemStack = new ItemStack(Items.SHULKER_BOX);

        // Remove item from shulker box
        ResourceHandler<ItemResource> itemHandler = itemStack.getCapability(Capabilities.Item.ITEM, ItemAccess.forStack(itemStack));
        int removed;
        try (var tx = Transaction.openRoot()) {
            itemHandler.insert(ItemResource.of(Items.APPLE), 1, tx);
            removed = itemHandler.extract(ItemResource.of(Items.APPLE), 1, tx);
            tx.commit();
        }

        helper.succeedIf(() -> {
            helper.assertTrue(removed == 1, Component.literal("Removed item is empty"));
            helper.assertTrue(itemHandler.getResource(0).isEmpty(), Component.literal("Item was not removed"));
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testItemItemHandlerCapItemBundleAdd(GameTestHelper helper) {
        // Create bundle itemstack
        ItemStack itemStack = new ItemStack(Items.BUNDLE);

        // Add item to shulker box
        ResourceHandler<ItemResource> itemHandler = itemStack.getCapability(Capabilities.Item.ITEM, ItemAccess.forStack(itemStack));
        int inserted;
        try (var tx = Transaction.openRoot()) {
            inserted = itemHandler.insert(ItemResource.of(Items.APPLE), 1, tx);
            tx.commit();
        }

        helper.succeedIf(() -> {
            helper.assertTrue(inserted == 1, Component.literal("Remaining of insertion is not empty"));
            helper.assertTrue(itemHandler.getResource(0).getItem() == Items.APPLE, Component.literal("Item was not added"));
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testItemItemHandlerCapItemBundleRemove(GameTestHelper helper) {
        // Create bundle itemstack
        ItemStack itemStack = new ItemStack(Items.BUNDLE);

        // Remove item from shulker box
        ResourceHandler<ItemResource> itemHandler = itemStack.getCapability(Capabilities.Item.ITEM, ItemAccess.forStack(itemStack));
        int removed;
        try (var tx = Transaction.openRoot()) {
            itemHandler.insert(ItemResource.of(Items.APPLE), 1, tx);
            removed = itemHandler.extract(ItemResource.of(Items.APPLE), 1, tx);
            tx.commit();
        }

        helper.succeedIf(() -> {
            helper.assertTrue(removed == 1, Component.literal("Removed item is empty"));
            helper.assertTrue(itemHandler.getResource(0).isEmpty(), Component.literal("Item was not removed"));
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testItemItemHandlerCapItemBundleAddRejectOverfullSameSlot(GameTestHelper helper) {
        // Create bundle itemstack
        ItemStack itemStack = new ItemStack(Items.BUNDLE);

        // Add item to shulker box
        ResourceHandler<ItemResource> itemHandler = itemStack.getCapability(Capabilities.Item.ITEM, ItemAccess.forStack(itemStack));
        int inserted1;
        int inserted2;
        try (var tx = Transaction.openRoot()) {
            inserted1 = itemHandler.insert(0, ItemResource.of(Items.APPLE), 32, tx);
            inserted2 = itemHandler.insert(0, ItemResource.of(Items.APPLE), 64, tx);
            tx.commit();
        }

        helper.succeedIf(() -> {
            helper.assertValueEqual(32, inserted1, "Inserted 1");
            helper.assertValueEqual(32, inserted2, "Inserted 2");
            helper.assertTrue(itemHandler.getResource(0).getItem() == Items.APPLE, "Item was not added");
            helper.assertValueEqual(64, itemHandler.getAmountAsInt(0), "Item stored count");
        });
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testItemItemHandlerCapItemShulkerboxModifiesThroughItemAccess(GameTestHelper helper) {
        assertModifiesThroughItemAccess(helper, new ItemStack(Items.SHULKER_BOX));
        helper.succeed();
    }

    @GameTest(template = TEMPLATE_EMPTY)
    public void testItemItemHandlerCapItemBundleModifiesThroughItemAccess(GameTestHelper helper) {
        assertModifiesThroughItemAccess(helper, new ItemStack(Items.BUNDLE));
        helper.succeed();
    }

    // Holders such as capability proxies are only notified of changes that go through the item access
    private static void assertModifiesThroughItemAccess(GameTestHelper helper, ItemStack itemStack) {
        AtomicBoolean changed = new AtomicBoolean();
        SimpleContainer container = new SimpleContainer(itemStack) {
            @Override
            public void setChanged() {
                super.setChanged();
                changed.set(true);
            }
        };
        ResourceHandler<ItemResource> itemHandler = itemStack.getCapability(Capabilities.Item.ITEM,
                ItemAccess.forHandlerIndexStrict(VanillaContainerWrapper.of(container), 0));
        try (var tx = Transaction.openRoot()) {
            helper.assertValueEqual(itemHandler.insert(ItemResource.of(Items.APPLE), 1, tx), 1, "inserted apples");
            tx.commit();
        }
        helper.assertTrue(itemHandler.getResource(0).is(Items.APPLE), "Item was not added");
        helper.assertTrue(changed.get(), "Container was not notified of the change");
    }

}
