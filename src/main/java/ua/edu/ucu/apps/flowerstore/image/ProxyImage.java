package ua.edu.ucu.apps.flowerstore.image;

import java.nio.file.Path;

/** A virtual proxy for RealImage: loads the real image on the first display, and only once. */
public class ProxyImage implements MyImage {
    private final Path path;
    private RealImage realImage;

    public ProxyImage(Path path) {
        this.path = path;
    }

    @Override
    public synchronized String display() {
        if (realImage == null) {
            realImage = new RealImage(path);
        }
        return realImage.display();
    }
}
