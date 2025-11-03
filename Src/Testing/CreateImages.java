package Testing;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class CreateImages {

    public static void main(String[] args) {
//        threextwo();
        twoxtwo();
    }

    public static void threextwo() {
        BufferedImage image = new BufferedImage(3, 2, BufferedImage.TYPE_INT_RGB);

        image.setRGB(0, 0, 0xff222222);
        image.setRGB(1, 0, 0xff666666);
        image.setRGB(2, 0, 0xff999999);
        image.setRGB(0, 1, 0xffbbbbbb);
        image.setRGB(1, 1, 0xffdddddd);
        image.setRGB(2, 1, 0xffffffff);

        try {
            ImageIO.write(image, "PNG", new File("threextwo.png"));
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    public static void twoxtwo() {
        BufferedImage image = new BufferedImage(2, 2, BufferedImage.TYPE_INT_RGB);

        image.setRGB(0, 0, 0xff222222);
        image.setRGB(1, 0, 0xff666666);
        image.setRGB(0, 1, 0xffbbbbbb);
        image.setRGB(1, 1, 0xffdddddd);

        try {
            ImageIO.write(image, "PNG", new File("twotwo.png"));
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
