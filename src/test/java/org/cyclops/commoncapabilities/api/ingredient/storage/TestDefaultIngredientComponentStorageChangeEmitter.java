package org.cyclops.commoncapabilities.api.ingredient.storage;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.cyclops.commoncapabilities.IngredientComponents;
import org.cyclops.commoncapabilities.api.capability.itemhandler.ItemMatch;
import org.cyclops.commoncapabilities.api.ingredient.storage.IIngredientComponentStorageChangeEmitter.Change;
import org.cyclops.commoncapabilities.ingredient.DataComparator;
import org.cyclops.cyclopscore.ingredient.collection.IIngredientCollection;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.sameInstance;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class TestDefaultIngredientComponentStorageChangeEmitter {

    private static final long MAX = Integer.MAX_VALUE;

    private DefaultIngredientComponentStorageChangeEmitter<ItemStack, Integer> emitter;
    private RecordingListener<ItemStack, Integer> listener;

    @BeforeAll
    public static void init() {
        // Bind components so ItemStack construction works in 26.1 (components are normally bound during resource reload)
        DataComponentMap defaultComponents = DataComponentMap.builder().set(DataComponents.MAX_STACK_SIZE, 64).build();
        Items.STONE.builtInRegistryHolder().bindComponents(defaultComponents);
        Items.DIRT.builtInRegistryHolder().bindComponents(defaultComponents);
        Items.AIR.builtInRegistryHolder().bindComponents(DataComponentMap.EMPTY);
        ItemMatch.DATA_COMPARATOR = DataComparator.INSTANCE = new DataComparator(null);
    }

    @BeforeEach
    public void beforeEach() {
        emitter = new DefaultIngredientComponentStorageChangeEmitter<>(IngredientComponents.ITEMSTACK);
        listener = new RecordingListener<>();
        emitter.addChangeListener(listener);
    }

    private static ItemStack stone(int count) {
        return new ItemStack(Items.STONE, count);
    }

    private static ItemStack dirt(int count) {
        return new ItemStack(Items.DIRT, count);
    }

    private static void assertEvent(Event<ItemStack, Integer> event, Change change, ItemStack... expected) {
        assertThat(event.change, is(change));
        List<ItemStack> remaining = Lists.newArrayList(event.instances);
        assertThat("Unexpected instances " + remaining, remaining.size(), is(expected.length));
        for (ItemStack expectedStack : expected) {
            int index = Iterables.indexOf(remaining, actual -> ItemStack.matches(actual, expectedStack));
            assertTrue(index >= 0, "Missing " + expectedStack + " in " + remaining);
            remaining.remove(index);
        }
    }

    @Test
    public void testGetComponent() {
        assertThat(emitter.getComponent(), is(IngredientComponents.ITEMSTACK));
    }

    @Test
    public void testEmitAddition() {
        emitter.emitAddition(stone(10));
        assertThat(listener.events.size(), is(1));
        assertEvent(listener.events.get(0), Change.ADDITION, stone(10));
    }

    @Test
    public void testEmitDeletion() {
        emitter.emitDeletion(stone(10));
        assertThat(listener.events.size(), is(1));
        assertEvent(listener.events.get(0), Change.DELETION, stone(10));
    }

    @Test
    public void testEmitWithQuantityIgnoresInstanceQuantity() {
        emitter.emitAddition(stone(3), 100);
        emitter.emitDeletion(stone(64), 7);
        assertThat(listener.events.size(), is(2));
        assertEvent(listener.events.get(0), Change.ADDITION, stone(100));
        assertEvent(listener.events.get(1), Change.DELETION, stone(7));
    }

    @Test
    public void testEmitSplitsAboveMaximumQuantity() {
        emitter.emitAddition(stone(1), MAX * 2 + 5);
        assertThat(listener.events.size(), is(1));
        assertEvent(listener.events.get(0), Change.ADDITION,
                stone(Integer.MAX_VALUE), stone(Integer.MAX_VALUE), stone(5));
    }

    @Test
    public void testEmitWithLongQuantityForEnergy() {
        DefaultIngredientComponentStorageChangeEmitter<Long, Boolean> energyEmitter =
                new DefaultIngredientComponentStorageChangeEmitter<>(IngredientComponents.ENERGY);
        RecordingListener<Long, Boolean> energyListener = new RecordingListener<>();
        energyEmitter.addChangeListener(energyListener);

        energyEmitter.emitAddition(MAX * 3);
        energyEmitter.beginBatch();
        energyEmitter.emitDeletion(10L);
        energyEmitter.emitDeletion(1L, 5);
        energyEmitter.endBatch();

        assertThat(energyListener.events.size(), is(2));
        assertThat(energyListener.events.get(0).change, is(Change.ADDITION));
        assertThat(Lists.newArrayList(energyListener.events.get(0).instances), is(Lists.newArrayList(MAX * 3)));
        assertThat(energyListener.events.get(1).change, is(Change.DELETION));
        assertThat(Lists.newArrayList(energyListener.events.get(1).instances), is(Lists.newArrayList(15L)));
    }

    @Test
    public void testEmittedInstancesAreCopies() {
        ItemStack stack = stone(10);
        emitter.emitAddition(stack);
        stack.setCount(1);
        stack.set(DataComponents.CUSTOM_NAME, Component.literal("changed"));
        assertEvent(listener.events.get(0), Change.ADDITION, stone(10));
    }

    @Test
    public void testEmitNothingForEmptyOrZero() {
        emitter.emitAddition(ItemStack.EMPTY);
        emitter.emitDeletion(ItemStack.EMPTY);
        emitter.emitAddition(stone(1), 0);
        emitter.emitDeletion(stone(1), 0);
        emitter.emitAddition(new ItemStack(Items.AIR, 5));
        assertThat(listener.events.size(), is(0));
    }

    @Test
    public void testEmitNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> emitter.emitAddition(stone(1), -1));
    }

    @Test
    public void testHasChangeListeners() {
        assertThat(emitter.hasChangeListeners(), is(true));
        emitter.removeChangeListener(listener);
        assertThat(emitter.hasChangeListeners(), is(false));
    }

    @Test
    public void testRemovedListenerReceivesNothing() {
        emitter.removeChangeListener(listener);
        emitter.emitAddition(stone(10));
        assertThat(listener.events.size(), is(0));
    }

    @Test
    public void testRemoveAbsentListener() {
        emitter.removeChangeListener(new RecordingListener<>());
        emitter.emitAddition(stone(10));
        assertThat(listener.events.size(), is(1));
    }

    @Test
    public void testAddListenerTwice() {
        emitter.addChangeListener(listener);
        emitter.emitAddition(stone(10));
        assertThat(listener.events.size(), is(1));
        emitter.removeChangeListener(listener);
        assertThat(emitter.hasChangeListeners(), is(false));
    }

    @Test
    public void testMultipleListenersReceiveSameCollection() {
        RecordingListener<ItemStack, Integer> listener2 = new RecordingListener<>();
        emitter.addChangeListener(listener2);
        emitter.emitAddition(stone(10));
        assertThat(listener2.events.size(), is(1));
        assertThat(listener2.events.get(0).instances, sameInstance(listener.events.get(0).instances));
    }

    @Test
    public void testListenerRemovedDuringNotification() {
        RecordingListener<ItemStack, Integer> listener2 = new RecordingListener<>();
        emitter.addChangeListener((change, instances) -> emitter.removeChangeListener(listener));
        emitter.addChangeListener(listener2);
        emitter.emitAddition(stone(10));
        emitter.emitAddition(stone(20));
        assertThat(listener.events.size(), is(1));
        assertThat(listener2.events.size(), is(2));
    }

    @Test
    public void testBatchCoalesces() {
        emitter.beginBatch();
        emitter.emitAddition(stone(10));
        emitter.emitAddition(stone(5));
        emitter.emitDeletion(dirt(3));
        emitter.emitAddition(dirt(1));
        emitter.emitDeletion(stone(2));
        assertThat(listener.events.size(), is(0));
        emitter.endBatch();

        assertThat(listener.events.size(), is(2));
        assertEvent(listener.events.get(0), Change.DELETION, dirt(2));
        assertEvent(listener.events.get(1), Change.ADDITION, stone(13));
    }

    @Test
    public void testBatchMultiplePrototypes() {
        ItemStack namedStone = stone(4);
        namedStone.set(DataComponents.CUSTOM_NAME, Component.literal("named"));

        emitter.beginBatch();
        emitter.emitAddition(stone(1));
        emitter.emitAddition(namedStone);
        emitter.emitAddition(dirt(2));
        emitter.emitAddition(namedStone);
        emitter.endBatch();

        ItemStack namedStoneExpected = namedStone.copyWithCount(8);
        assertThat(listener.events.size(), is(1));
        assertEvent(listener.events.get(0), Change.ADDITION, stone(1), namedStoneExpected, dirt(2));
    }

    @Test
    public void testBatchResetEmitsNetDifference() {
        emitter.beginBatch();
        emitter.emitDeletion(stone(10));
        emitter.emitDeletion(dirt(5));
        emitter.emitAddition(stone(10));
        emitter.emitAddition(dirt(7));
        emitter.endBatch();

        assertThat(listener.events.size(), is(1));
        assertEvent(listener.events.get(0), Change.ADDITION, dirt(2));
    }

    @Test
    public void testBatchNetZeroEmitsNothing() {
        emitter.beginBatch();
        emitter.emitAddition(stone(10));
        emitter.emitDeletion(stone(10));
        emitter.endBatch();
        assertThat(listener.events.size(), is(0));
    }

    @Test
    public void testBatchSplitsAboveMaximumQuantity() {
        emitter.beginBatch();
        emitter.emitAddition(stone(1), MAX);
        emitter.emitAddition(stone(1), MAX);
        emitter.emitAddition(stone(1), 3);
        emitter.emitDeletion(dirt(1), MAX + 1);
        emitter.endBatch();

        assertThat(listener.events.size(), is(2));
        assertEvent(listener.events.get(0), Change.DELETION, dirt(Integer.MAX_VALUE), dirt(1));
        assertEvent(listener.events.get(1), Change.ADDITION,
                stone(Integer.MAX_VALUE), stone(Integer.MAX_VALUE), stone(3));
    }

    @Test
    public void testNestedBatch() {
        emitter.beginBatch();
        emitter.emitAddition(stone(1));
        emitter.beginBatch();
        emitter.emitAddition(stone(2));
        emitter.endBatch();
        assertThat(listener.events.size(), is(0));
        emitter.emitAddition(stone(3));
        emitter.endBatch();

        assertThat(listener.events.size(), is(1));
        assertEvent(listener.events.get(0), Change.ADDITION, stone(6));
    }

    @Test
    public void testEmitAfterBatchIsImmediate() {
        emitter.beginBatch();
        emitter.emitAddition(stone(1));
        emitter.endBatch();
        emitter.emitAddition(stone(2));

        assertThat(listener.events.size(), is(2));
        assertEvent(listener.events.get(0), Change.ADDITION, stone(1));
        assertEvent(listener.events.get(1), Change.ADDITION, stone(2));
    }

    @Test
    public void testEmptyBatchEmitsNothing() {
        emitter.beginBatch();
        emitter.endBatch();
        assertThat(listener.events.size(), is(0));
    }

    @Test
    public void testBatchWithoutListenersIsDiscarded() {
        emitter.removeChangeListener(listener);
        emitter.beginBatch();
        emitter.emitAddition(stone(1));
        emitter.addChangeListener(listener);
        emitter.emitAddition(stone(2));
        emitter.endBatch();

        // Changes before the listener was added are not emitted to it
        assertThat(listener.events.size(), is(1));
        assertEvent(listener.events.get(0), Change.ADDITION, stone(2));
    }

    @Test
    public void testBatchListenerRemovedBeforeEnd() {
        emitter.beginBatch();
        emitter.emitAddition(stone(1));
        emitter.removeChangeListener(listener);
        emitter.endBatch();
        assertThat(listener.events.size(), is(0));
    }

    @Test
    public void testEndBatchWithoutBegin() {
        try {
            emitter.endBatch();
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            // Expected
        }
        emitter.beginBatch();
        emitter.endBatch();
        try {
            emitter.endBatch();
            fail("Expected IllegalStateException");
        } catch (IllegalStateException e) {
            // Expected
        }
    }

    @Test
    public void testBatchStateIsResetWhenListenerThrows() {
        RuntimeException exception = new RuntimeException("listener failure");
        IIngredientComponentStorageChangeEmitter.IChangeListener<ItemStack, Integer> throwingListener = (change, instances) -> {
            throw exception;
        };
        emitter.removeChangeListener(listener);
        emitter.addChangeListener(throwingListener);
        emitter.beginBatch();
        emitter.emitAddition(stone(1));
        try {
            emitter.endBatch();
            fail("Expected exception");
        } catch (RuntimeException e) {
            assertThat(e, sameInstance(exception));
        }

        emitter.removeChangeListener(throwingListener);
        emitter.addChangeListener(listener);
        emitter.beginBatch();
        emitter.emitAddition(stone(2));
        emitter.endBatch();
        assertThat(listener.events.size(), is(1));
        assertEvent(listener.events.get(0), Change.ADDITION, stone(2));
    }

    private static class Event<T, M> {
        private final Change change;
        private final IIngredientCollection<T, M> instances;

        private Event(Change change, IIngredientCollection<T, M> instances) {
            this.change = change;
            this.instances = instances;
        }
    }

    private static class RecordingListener<T, M> implements IIngredientComponentStorageChangeEmitter.IChangeListener<T, M> {
        private final List<Event<T, M>> events = Lists.newArrayList();

        @Override
        public void onChange(Change change, IIngredientCollection<T, M> instances) {
            events.add(new Event<>(change, instances));
        }
    }

}
