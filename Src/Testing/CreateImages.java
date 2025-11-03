package Testing;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class CreateImages {

    public static void main(String[] args) {
//        threextwo();
//        twoxtwo();
//        threexthree();
//        fourxone(); //works
        fivexfour();
    }

    public static void fivexfour() {
        BufferedImage image = new BufferedImage(5, 4, BufferedImage.TYPE_INT_RGB);

        image.setRGB(0, 0, 0xff222222);
        image.setRGB(1, 0, 0xff666666);
        image.setRGB(2, 0, 0xff999999);
        image.setRGB(3, 0, 0xffbbbbbb);
        image.setRGB(4, 0, 0xffdddddd);
        image.setRGB(0, 1, 0xffffffff);
        image.setRGB(1, 1, 0xff222222);
        image.setRGB(2, 1, 0xff666666);
        image.setRGB(3, 1, 0xff999999);
        image.setRGB(4, 1, 0xffbbbbbb);
        image.setRGB(0, 2, 0xffdddddd);
        image.setRGB(1, 2, 0xffffffff);
        image.setRGB(2, 2, 0xff222222);
        image.setRGB(3, 2, 0xff666666);
        image.setRGB(4, 2, 0xff999999);
        image.setRGB(0, 3, 0xffbbbbbb);
        image.setRGB(1, 3, 0xffdddddd);
        image.setRGB(2, 3, 0xffffffff);
        image.setRGB(3, 3, 0xff222222);
        image.setRGB(4, 3, 0xff666666);

        try {
            ImageIO.write(image, "PNG", new File("fivexfour.png"));
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

    }

    public static void fourxone() {
        BufferedImage image = new BufferedImage(4, 1, BufferedImage.TYPE_INT_RGB);

        image.setRGB(0, 0, 0xff222222);
        image.setRGB(1, 0, 0xff666666);
        image.setRGB(2, 0, 0xff999999);
        image.setRGB(3, 0, 0xffbbbbbb);

        try {
            ImageIO.write(image, "PNG", new File("fourxone.png"));
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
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

    public static void threexthree() {
        BufferedImage image = new BufferedImage(3, 3, BufferedImage.TYPE_INT_RGB);

        image.setRGB(0, 0, 0xff222222);
        image.setRGB(1, 0, 0xff666666);
        image.setRGB(2, 0, 0xff999999);
        image.setRGB(0, 1, 0xffbbbbbb);
        image.setRGB(1, 1, 0xffdddddd);
        image.setRGB(2, 1, 0xffffffff);
        image.setRGB(0, 2, 0xffbbbbbb);
        image.setRGB(1, 2, 0xffdddddd);
        image.setRGB(2, 2, 0xffffffff);

        try {
            ImageIO.write(image, "PNG", new File("threexthree.png"));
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
