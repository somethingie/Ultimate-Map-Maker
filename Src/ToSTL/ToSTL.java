package ToSTL;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * TODO:
 * - [x] flip!!
 * - [x] get images from desired folder
 * - [ ] binary
 * - [ ] very precise maker
 */


/**
 * This class will be used to transform images to .stl files.
 */
public class ToSTL {

    private String inputfilename = "Src/ToSTL/img.png";
    private String outputfilename = "Result/stl.stl";
    boolean precise; //if use vertex for every corner of the square or for every middle of the square (4 vs 1 vertex per pixel)
    float z_offset = (float) 0.1;
    float z_scale = 1; //how high should it go


    public static void main(String[] args) {
        ToSTL obj = new ToSTL(null, null, false);
    }

    public ToSTL(String inputfilename, String outputfilename, boolean precise) {
        System.out.println("Current working directory: " + System.getProperty("user.dir"));
        if (inputfilename != null && inputfilename.toLowerCase().matches("[a-z]+\\.png")) {
            this.inputfilename = inputfilename;
        }

        if (outputfilename != null && outputfilename.toLowerCase().matches("[a-z]+\\.stl")) {
            this.outputfilename = outputfilename;
        }
        this.precise = precise;

        System.out.println("Input filename: " + this.inputfilename + " \nOutputfilename: " + this.outputfilename);
        transform();
    }

    /**
     * Function that does the transformation.
     */
    private void transform() {
        try {
            BufferedImage image =
                    ImageIO.read(new File(inputfilename));

            if (image == null) {
                System.out.println("sorry, we could not find the image at " + this.inputfilename);
            }

            int length = image.getHeight();
            int width = image.getWidth();

            if (length > 1000 || width > 1000) {
                System.out.println("We are sorry, that image is too chonky for us. Try again when we have moved away from ASCII STL");
            }

            try (FileWriter writer = new FileWriter(outputfilename)) {

                writer.write("solid SUPER MAP MAKER\n"); //starting text

                makebase(writer, length, width);
                makeumbrella(writer, image, length, width);// make top layer and sides.

                writer.write("endsolid SUPER MAP MAKER");
            }
        } catch (IOException e){
                System.out.println("Error writing to stl file \n" + e.getMessage());
        }
    }

    /**
     * Makes the top layer.
     *
     * @param writer
     */
    public void makeumbrella(FileWriter writer, BufferedImage image, int length, int width) throws IOException {
        float div = 1; // to make all squares fit the space of 1x1.
        if (length > width || length == width) {
            div = length - 1;
        } else {
            div = width - 1;
        }

        if (div > 1000000) {
            System.out.println("ERROR: div > 1000000");
            return;
        }

        float z;
        boolean x_edge;
        boolean y_edge;
        Vertex a;
        Vertex b;
        Vertex c;
        Vertex d;

        for (int y = 0; y < length; y++) {
            if (y == length - 1 && y != 0) {
                break;
            }
            y_edge = (y == length - 1); //used to get pixel value.
            int x = 0;

//            z = ((image.getRGB(x, y) >> 16) & 0xff) / (float) 255; // it should be grayscale, in which case r, g and b should have the same value. We don't check this.
            z = ((image.getRGB(width - x - 1, y) >> 16) & 0xff) / (float) 255; // it should be grayscale, in which case r, g and b should have the same value. We don't check this.
            d = new Vertex(x, y / div, z + z_offset); //these values will go to a next, then be overwritten with the actual values.

//            int pixel = image.getRGB(x, y + (y_edge? 0 : 1));
            int pixel = image.getRGB(width - 1 - x, (y + (y_edge? 0 : 1)));
            z = ((pixel >> 16) & 0xff) / (float) 255;
            b = new Vertex(x, (y + 1)/ div, z + z_offset); //these values will go to c in the next loop

            for (x = 0; x < width; x++) {
                if (x == width - 1 && x != 0) {
                    continue;
                }

                a = d; //gets used in next iteration
                c = b;

                x_edge = (x == width - 1); //used to get correct pixel value.
//                z = ((image.getRGB((x + (x_edge? 0 : 1)), (y + (y_edge? 0 : 1))) >> 16) & 0xff) / (float) 255;
                z = ((image.getRGB(width - 1 - (x + (x_edge? 0 : 1)), (y + (y_edge? 0 : 1))) >> 16) & 0xff) / (float) 255;

                b = new Vertex((x + 1) / div, (y + 1) / div, z + z_offset);

//                z = ((image.getRGB((x + (x_edge? 0 : 1)), y) >> 16) & 0xff) / (float) 255;
                z = ((image.getRGB(width - 1 - (x + (x_edge? 0 : 1)), y) >> 16) & 0xff) / (float) 255;
                d = new Vertex((x + 1) / div, y / div, z + z_offset);

                createTriangle(writer, a, b, c);
                createTriangle(writer, a, d, b);

                if (y != 0 && x != 0 && (y + 1) != length - 1 && (x + 1) != width - 1) {
                    continue;
                }

                Vertex groundA = new Vertex(a.x, a.y, 0);
                Vertex groundB = new Vertex(b.x, b.y, 0);
                Vertex groundC = new Vertex(c.x, c.y, 0);
                Vertex groundD = new Vertex(d.x, d.y, 0);

                if (y == 0) {
                    createTriangle(writer, a, d, groundA);
                    createTriangle(writer, d, groundD, groundA);
                }
                if (x == 0) {
                    createTriangle(writer, a, groundA, groundC);
                    createTriangle(writer, c, a, groundC);
                }
                if ((y + 1) == length - 1 || length == 1) {
                    createTriangle(writer, c, groundC, groundB);
                    createTriangle(writer, b, c, groundB);
                }
                if ((x + 1) == width - 1 || width == 1) {
                    createTriangle(writer, b, groundB, groundD);
                    createTriangle(writer, d, b, groundD);
                }
            }
        }
    }

    /**
     * Translate bottom layer of map into stl format.
     *
     * @param writer writer for file it writes in.
     * @param length height of picture.
     * @param width  width of picture.
     */
    public void makebase(FileWriter writer, int length, int width) throws IOException {
        float div = 1; // to make all squares fit the space.
        if (length > width || length == width) {
            div = length - 1;
        } else {
            div = width - 1;
        }

        if (div > 1000000) {
            System.out.println("ERROR: div > 1000000");
            return;
        }

        float z = 0; //in the base all the z's touch the floor.

        for (int y = 0; y < length; y++) {
            if (y == length - 1 && y != 0) {
                break;
            }
            int x = 0;
            Vertex a = new Vertex(x, y / div, z);
            Vertex c = new Vertex(x, (y + 1) / div, z);

            for (x = 0; x < width - 1; x++) {
                if (x == width - 1 && x != 0) {
                    break;
                }

                Vertex b = new Vertex((x + 1) / div, (y + 1) / div, z);
                Vertex d = new Vertex((x + 1) / div, y / div, z);

                createTriangle(writer, a, b, c);
                createTriangle(writer, a, d, b);

                a = d; //gets used in next iteration
                c = b;
            }
        }
    }


    public void createTriangle(FileWriter writer, Vertex one, Vertex two, Vertex three) throws IOException {
        //normalvector should point away from 0.5, 0.5, 0.001. Not x, y, nor z may be closing in on that.

        //calculate normal:
        float ni, nj, nk;
        Vertex newone = new Vertex(one.x - three.x, one.y - three.y, one.z - three.z); //adjusted for calculation of normal
        Vertex newtwo = new Vertex(two.x - three.x, two.y - three.y, two.z - three.z);
        ni = newone.y * newtwo.z - newone.z * newtwo.y;
        nj = newone.z * newtwo.x - newone.x * newtwo.z;
        nk = newone.x * newtwo.y - newone.y * newtwo.x;
        //end calculate normal

        writer.write(String.format("facet normal %f %f %f\n", ni, nj, nk));
        writer.write("outer loop\n");

        writer.write(String.format("vertex %f %f %f\n", one.x, one.y, one.z));
        writer.write(String.format("vertex %f %f %f\n", two.x, two.y, two.z));
        writer.write(String.format("vertex %f %f %f\n", three.x, three.y, three.z));

        writer.write("endloop\n");
        writer.write("endfacet\n");
    }

}