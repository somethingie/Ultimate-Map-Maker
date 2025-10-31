package MercaTORT;
import java.awt.*;

public class Column extends Component {
    private int currentColumn;
    private Transformation wholePicture;
    private double mercatorAtDEGREE;
    private int lastPixelDrawn;

    /**
     * Constructor for a column.
     *
     * @param currentColumn column that this is.
     * @param wholePicture  instance of picture that called this class.
     */
    public Column(int currentColumn, Transformation wholePicture) {
        this.currentColumn = currentColumn;
        this.wholePicture = wholePicture;
        this.lastPixelDrawn = 1;
        mercatorAtDEGREE = mercatorForDegree(wholePicture.DEGREE);
        if (wholePicture.IS_NORTH) {
            whereDoDegreesStartNorth();
        } else {
            cry();
//            whereDoDegreesStartSouth();
        }
    }

    /**
     * Tells you where the degrees start and then does stuff with it.
     * For the difference we need to know the current and previous y location of the change of latitudes, so we save both.
     * Then we send both to the difference checker.
     */
    private void whereDoDegreesStartNorth() {
        int i = 0;
        int prevYLocation = wholePicture.ogMap.getHeight();
        while (i < wholePicture.DEGREE + 1) {
            int pixel = (int) (wholePicture.ogMap.getHeight() * (mercatorForDegree(i) / mercatorAtDEGREE));
            int yLocation = (wholePicture.ogMap.getHeight() - pixel);
            checkDifference(yLocation, prevYLocation);
//            System.out.println("(" + currentColumn + ", " + yLocation + ")");
            prevYLocation = yLocation;
            i++;
        }
    }

    /**
     * Checks the difference between the latitude lines, to see how to fill it up. It will fill it up smallest inclusive.
     *
     * @param smallest smallest number given, e.g. highest pixel.
     * @param biggest  biggest number given, e.g. lowest pixel.
     */
    private void checkDifference(int smallest, int biggest) { //smallest is also the last index to be filled, biggest is too high
        int difference = biggest - smallest;
//        System.out.println("dif: " + difference);
        if (difference <= wholePicture.PIXELS_PER_DEGREE) {
            ifEnoughPixels(difference, smallest);
        } else {

            int[] allValuesEver = new int[difference];
            int tempSmaller = biggest - 1;
            int j = 0;
            while (tempSmaller >= smallest) {
//                System.out.println("We need to fill these: " + tempSmaller); //Checks out!!
                int colour = (wholePicture.ogMap.getRGB(currentColumn, tempSmaller) & 0xFF0000FF);
                allValuesEver[j] = colour;
                tempSmaller--;
                j++;
            }

            int[][] groups = new int[wholePicture.PIXELS_PER_DEGREE][]; // right amount of arrays

            int smallestAmountOfElements = difference / wholePicture.PIXELS_PER_DEGREE;
//            System.out.println("smallestAmountOfElements " + smallestAmountOfElements);
            int toBeDistributed = difference % wholePicture.PIXELS_PER_DEGREE;
//            System.out.println("toBeDistributed " + toBeDistributed);

            int i = 0;
            int indexAllValuesEver = 0;

            while (i < wholePicture.PIXELS_PER_DEGREE) {//per array
                if (toBeDistributed > 0) {
                    groups[i] = new int[smallestAmountOfElements + 1];
                    toBeDistributed--;
                } else {
                    groups[i] = new int[smallestAmountOfElements];
                }

                for (int k = 0; k < groups[i].length; k++) {
                    if (indexAllValuesEver < allValuesEver.length) {
                        groups[i][k] = allValuesEver[indexAllValuesEver];
                        indexAllValuesEver++;
                    }
                }

                i++;
            }

            // make this value be in the right spots (e.g. 0xFFVvVvVv)

            for (int k = 0; k < groups.length; k++) {


                int yLocation = (wholePicture.newMap.getHeight() - (lastPixelDrawn));

                int allColumn = currentColumn; //this is to add it to all columns
//                while (allColumn < wholePicture.ogMap.getWidth()) {
                    int sum = 0;
                    for (int l = 0; l < groups[k].length; l++) {
                        sum += groups[k][l];
                    }
                    int average = sum / groups[k].length;
                    int colour = 0xFF000000 | average << 16 | average << 8 | average;


//                    System.out.println("col, row, colour: " + allColumn + ", " + yLocation + ", " + colour);
                    wholePicture.newMap.setRGB(allColumn, yLocation, colour);
//                    allColumn++;
//                }
                lastPixelDrawn++;

            }
            cry();
        }
    }


    /**
     * Selects all the rows that can be filled and fills em in every column.
     *
     * @param difference amount of squares to be filled.
     * @param smallest   smallest pixel index of the latitude rows.
     */
    private void ifEnoughPixels(int difference, int smallest) {
        while (difference > 0) { //starts at about 3-ish
            int ylocationOldMap = (smallest + difference - 1);
            int ylocationNewMap = (wholePicture.newMap.getHeight() - (lastPixelDrawn));

            int i = currentColumn; //this is to add it to all columns
//            while (i < wholePicture.ogMap.getWidth()) {
                int colour = wholePicture.ogMap.getRGB(i, ylocationOldMap);
                wholePicture.newMap.setRGB(i, ylocationNewMap, colour);
//                System.out.println("added: " + ylocationOldMap);
//                i++;
//            }
            lastPixelDrawn++;
            difference--;
        }
    }

    /**
     * Method that checks the mercatorValue for certain degrees.
     *
     * @param degree Degree you want to know the mercator value at.
     * @return Mercator value.
     */
    private double mercatorForDegree(int degree) {
        double latitudeInRadians = Math.toRadians(degree);
        return Math.log(Math.tan(Math.PI / 4 + latitudeInRadians / 2));
    }

    public void cry() {
        //filler method.
    }


//    /**
//     * print out all the pixel heights where a new degree commences.
//     * Because of the symmetry of earth this only checks for the northern hemisphere
//     */
//    private void whereDoDegreesStartNorth() {
//        int i = wholePicture.DEGREE - 1;
//        int prevPixel = wholePicture.DEGREE - 1;
//        while (i >= 0) {
//            int pixel = (int) (wholePicture.ogMap.getHeight() * (mercatorForDegree(i)/mercatorAtDEGREE));
//            System.out.println("(" + currentColumn + ", " + pixel + ")");
//            checkDiff(pixel, prevPixel);
//
//            int difference = prevPixel - pixel;
//            if (difference > wholePicture.PIXELS_PER_DEGREE) {
//                combiningPixels(pixel, prevPixel);
//            } else {
//                int tempPixel = pixel;
//                while (tempPixel < prevPixel) {
//                    int pixelColour = wholePicture.ogMap.getRGB(currentColumn, tempPixel);
//                    writeToFile(tempPixel, pixelColour);
//                    tempPixel++;
//                }
//            }
//
//
//
//            prevPixel = pixel;
//            i--;
//        }
//    }
//
//    /**
//     * print out all the pixel heights where a new degree commences.
//     * Because of the symmetry of earth this only checks for the southern hemisphere
//     */
//    private void whereDoDegreesStartSouth() {
//        int i = 0;
//        int prevPixel = 0;
//        while (i < wholePicture.DEGREE) {
//            int pixel = (int) (wholePicture.ogMap.getHeight() * (mercatorForDegree(i)/mercatorAtDEGREE));
//            System.out.println("(" + currentColumn + ", " + pixel + ")");
//
//            int difference = pixel - prevPixel;
//            if (difference > wholePicture.PIXELS_PER_DEGREE) {
//                combiningPixels(prevPixel, pixel);
//            } else {
//                int tempPrevPixel = prevPixel;
//                while (tempPrevPixel < pixel) {
//                    int pixelColour = wholePicture.ogMap.getRGB(currentColumn, tempPrevPixel);
//                    writeToFile(tempPrevPixel, pixelColour);
//                    tempPrevPixel++;
//                }
//            }
//
//            prevPixel = pixel;
//            i++;
//        }
//    }
//

//
//    /**
//     * Checks the difference between the pixels to see if it should be shortened or not.
//     * @param oldPixel current latitude.
//     * @param newPixel next latitude.
//     */
//    private void checkDiff(int oldPixel, int newPixel) {
//        int difference = newPixel - oldPixel;
//        if (difference > wholePicture.PIXELS_PER_DEGREE) {
//            combiningPixels(oldPixel, newPixel);
//        } else {
//            while (oldPixel < newPixel) {
//                int pixelColour = wholePicture.ogMap.getRGB(currentColumn, oldPixel);
//                writeToFile(oldPixel, pixelColour);
//                oldPixel++;
//            }
//        }
//    }
//
//    private void combiningPixels(int oldPixel, int newPixel) {
//        //lowerbound inclusive, higherbound exclusive
//        System.out.println("This one is " + (newPixel - oldPixel) + " long and will be implemented in a sec.");
//    }
//
//    private void writeToFile(int height, int colour) {
//        wholePicture.newMap.setRGB(currentColumn, height, colour);
//    }
//

}
