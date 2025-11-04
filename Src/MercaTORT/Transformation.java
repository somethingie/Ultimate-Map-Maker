package MercaTORT;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/**
 * This class will be used to calculate the transformation, and later on probably the entire project, since it turns
 * out to be smaller than expected.
 */
public class Transformation {
    public final int PIXELS_PER_DEGREE = 4;
    public final int DEGREE = 71; //north most degree on the map
    private final String MAP_PATH_NAME = "MapPicture2.png"; //To the old map
    public final boolean IS_NORTH = true;

    private int newHeightInPixels;
    private int widthInPixels;
    public BufferedImage ogMap; //the original map
    public BufferedImage newMap; //the new map

    /**
     * Main method, makes new instance of transformation.
     * @param args not used.
     */
    public static void main(String[] args) {
        new Transformation();
    }


    /**
     * New instance.
     */
    private Transformation() {
        try {
            this.ogMap = ImageIO.read(Objects.requireNonNull(this.getClass().getResource(MAP_PATH_NAME)));
            calculateNewSizeInPixels();
            lookThroughColumns();
        } catch (IOException e) {
            System.out.println("Error loading image");
        }
    }

    /**
     * Calculates, based on the two variables defined at the top, the height that this new file will have.
     * This is 1. to make the file 2. To test the logic.
     */
    private void calculateNewSizeInPixels() {
        newHeightInPixels = PIXELS_PER_DEGREE * DEGREE;
        widthInPixels = ogMap.getWidth();

        System.out.println("ogMap " + ogMap.getHeight() + " " + ogMap.getWidth());
        System.out.println("The map will have height " + newHeightInPixels + " and width " + widthInPixels);
        System.out.println("Oh, and the width is " + (int)Math.round((double)ogMap.getWidth() / 360) + " pixels per degree");
    }

    /**
     * Makes the actual image.
     * TODO: Might cause concurrency issues.
     */
    private void lookThroughColumns() {
        newMap = new BufferedImage(widthInPixels, newHeightInPixels, BufferedImage.TYPE_INT_RGB);
        int i = 0;
        while (i < ogMap.getWidth()) {
            new Column(i, this);
            i++;
        }
        try {
            ImageIO.write(newMap, "PNG", new File("MercaTORT/equidistent.png"));
        } catch (IOException e) {
            System.out.println("Error creating image");
        }
    }
}
