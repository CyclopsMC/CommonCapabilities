package org.cyclops.commoncapabilities.ingredient.storage;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;
import org.cyclops.commoncapabilities.IngredientComponents;
import org.cyclops.commoncapabilities.api.ingredient.IngredientComponent;
import org.cyclops.commoncapabilities.api.ingredient.storage.IIngredientComponentStorage;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

/**
 * Sums over storages with near-unlimited (e.g. creative) slots must saturate instead of overflowing.
 */
public class TestStorageWrapperOverflow {

    @Test
    public void testResourceHandlerMaxQuantitySaturates() {
        ResourceHandler<FluidResource> inner = new ResourceHandler<>() {
            @Override
            public int size() {
                return 2;
            }

            @Override
            public FluidResource getResource(int index) {
                return FluidResource.EMPTY;
            }

            @Override
            public long getAmountAsLong(int index) {
                return 0;
            }

            @Override
            public long getCapacityAsLong(int index, FluidResource resource) {
                return Long.MAX_VALUE;
            }

            @Override
            public boolean isValid(int index, FluidResource resource) {
                return true;
            }

            @Override
            public int insert(int index, FluidResource resource, int amount, TransactionContext transaction) {
                return 0;
            }

            @Override
            public int extract(int index, FluidResource resource, int amount, TransactionContext transaction) {
                return 0;
            }
        };
        IngredientComponentStorageWrapperHandlerResourceHandler.ComponentStorageWrapper<FluidResource, FluidStack, Integer> storage =
                new IngredientComponentStorageWrapperHandlerResourceHandler.ComponentStorageWrapper<>(IngredientComponents.FLUIDSTACK, inner, IngredientComponent.FLUIDSTACK_CONVERTER);
        assertThat(storage.getMaxQuantity(), is(Long.MAX_VALUE));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testEnergyAmountSaturates() {
        IIngredientComponentStorage<Long, Boolean> storage = (IIngredientComponentStorage<Long, Boolean>) Proxy.newProxyInstance(
                IIngredientComponentStorage.class.getClassLoader(),
                new Class<?>[]{IIngredientComponentStorage.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("iterator")) {
                        return List.of(Long.MAX_VALUE, Long.MAX_VALUE).iterator();
                    }
                    throw new UnsupportedOperationException(method.getName());
                });
        IngredientComponentStorageWrapperHandlerEnergyHandler.EnergyStorageWrapper wrapper =
                new IngredientComponentStorageWrapperHandlerEnergyHandler.EnergyStorageWrapper(storage);
        // The amount is additionally clamped to the int range
        assertThat(wrapper.getAmountAsLong(), is((long) Integer.MAX_VALUE));
    }

}
