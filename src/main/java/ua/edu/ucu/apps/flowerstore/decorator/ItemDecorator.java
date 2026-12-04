package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator: keeps the wrapped item and forwards to it. Subclasses add their own price and
 * description on top of what the wrapped item returns.
 */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        this.item = item;
    }

    @Override
    public double getPrice() {
        return item.getPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription();
    }
}
