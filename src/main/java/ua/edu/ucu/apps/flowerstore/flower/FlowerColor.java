package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours. Each colour keeps its hex code, which is also returned from toString().
 *
 * <p>An enum is better than a String field with a setter: only the listed colours are possible,
 * so a typo or an arbitrary string like "banana" cannot get into a flower.
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String hex;

    FlowerColor(String hex) {
        this.hex = hex;
    }

    @Override
    public String toString() {
        return hex;
    }
}
