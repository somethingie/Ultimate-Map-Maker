package Testing;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Makes a file of 100 by 100 which is just white.
 */
public class TesingCreatingImages {

    public static void main(String[] args) {
        new TesingCreatingImages();
    }

    public TesingCreatingImages() {
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                int pixel = 0xffffffff;
                image.setRGB(x, y, pixel);
            }
        }
        try {
             ImageIO.write(image, "PNG", new File("output.png"));
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
