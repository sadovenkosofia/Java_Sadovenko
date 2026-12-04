package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A bucket of packs. getPrice() asks each pack for its price (pack.getPrice()) instead of reaching
 * through pack.getFlower() to the flower: that keeps the Law of Demeter ("talk only to friends").
 */
public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        if (pack == null) {
            throw new IllegalArgumentException("pack must not be null");
        }
        packs.add(pack);
    }

    public List<FlowerPack> getPacks() {
        return Collections.unmodifiableList(packs);
    }

    @Override
    public double getPrice() {
        double sum = 0;
        for (FlowerPack pack : packs) {
            sum += pack.getPrice();
        }
        return sum;
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
