package ToSTL;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * TODO:
 * - [ ] Base maker
 * - [ ] top plane maker
 * - [ ] side maker
 * - [ ] very precise maker
 */



/**
 * This class will be used to transform images to .stl files.

 * lengths:
 * height:
 * width:
 */
public class ToSTL {

    private String inputfilename = "equidistent.png";
    static String outputfilename = "Result//stl.stl";
    File outputfile;
    boolean precise; //if use vertex for every corner of the square or for every middle of the square (4 vs 1 vertex per pixel)
    float z_offset = (float) 0.1;

    public static void main(String[] args) {
        ToSTL obj = new ToSTL(null, false);
    }

    public ToSTL(String inputfilename, boolean precise) {
        if (inputfilename != null && !inputfilename.equals("")) {
            this.inputfilename = inputfilename;
        }
        this.precise = precise;
    }

    /**
     * Function that does the transformation.
     */
    private void transform() {
        try (FileWriter writer = new FileWriter(outputfilename)){
            outputfile = new File(outputfilename);
            writer.write("solid SUPER MAP MAKER\n"); //starting text

            BufferedImage image = ImageIO.read(this.getClass().getResource(inputfilename));

            int length = image.getHeight();
            int width = image.getWidth();

            //how big is the picture?
            //make a base for that size.
            makebase(writer, length, width);
            makeumbrella(writer, image, length, width);// make top layer and sides.

            //read png
            //calculate pixel placement
            //put in a file.

            writer.write("endsolid SUPER MAP MAKER");
        } catch (IOException e){
            System.out.println("Error writing to stl file");
        }
    }

    private void printimage(BufferedImage image) {
        int w = image.getWidth();
        int h = image.getHeight();
        System.out.println("width, height: " + w + ", " + h);

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                System.out.println("x,y: " + j + ", " + i);
                int pixel = image.getRGB(j, i);
                int alpha = (pixel >> 24) & 0xff;
                int red = (pixel >> 16) & 0xff;
                int green = (pixel >> 8) & 0xff;
                int blue = (pixel) & 0xff;
                System.out.println("argb: " + alpha + ", " + red + ", " + green + ", " + blue + "\n");
            }
        }
    }


    /**
     * Makes the top layer.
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

        printimage(image);

        int x = 0;
        float z;

        for (int y = 0; y < length - 1; y++) {
            System.out.println(x + " " + y);
            z = ((image.getRGB(x, y) >> 16) & 0xff) / (float)255; // it should be grayscale, in which case r, g and b should have the same value. We don't check this.
            System.out.println(z);
            Vertex a = new Vertex(0, y/div, z + z_offset);

            System.out.println(x + " " + (y + 1));
            System.out.println(String.format("img - our: %d,%d - %d,%d", width, length, x, (y + 1)));
            int pixel = image.getRGB(x, (y + 1));
            z = ((pixel >> 16) & 0xff) / (float)255;
            System.out.println(z);
            Vertex c = new Vertex(0, (y + 1)/div, z + z_offset);

            for (x = 0; x < width - 1; x++) {

                System.out.println((x + 1) + " " + (y + 1));
                z = ((image.getRGB((x + 1), (y + 1)) >> 16) & 0xff) / (float)255;
                System.out.println(z);
                Vertex b = new Vertex((x + 1)/div, (y + 1)/div, z + z_offset);

                System.out.println((x + 1) + " " + y);
                z = ((image.getRGB((x + 1), y) >> 16) & 0xff) / (float)255;
                System.out.println(z);
                Vertex d = new Vertex((x + 1)/div, y/div, z + z_offset);

                createTriangle(writer, a, b, c);
                createTriangle(writer, a, d, b);

                if (y == 0 || x == 0) {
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
                    if ((y + 1) == length - 1) {
                        createTriangle(writer, c, groundC, groundB);
                        createTriangle(writer, b, c, groundB);
                    }
                    if ((x + 1) == width - 1) {
                        createTriangle(writer, b, groundB, groundD);
                        createTriangle(writer, d, b, groundD);
                    }
                }



                a = d; //gets used in next iteration
                c = b;
            }
        }
    }

    /**
     * Translate bottom layer of map into stl format.
     * @param writer writer for file it writes in.
     * @param length height of picture.
     * @param width width of picture.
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

        for (int y = 0; y < length - 1; y++) {
            Vertex a = new Vertex(0, y/div, z);
            Vertex c = new Vertex(0, (y + 1)/div, z);

            for (int x = 0; x < width - 1; x++) {
                Vertex b = new Vertex((x + 1)/div, (y + 1)/div, z);
                Vertex d = new Vertex((x + 1)/div, y/div, z);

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
        Vertex newone = new Vertex(one.x - three.x, one.y - three.y, one.z - three.z);
        Vertex newtwo = new Vertex(two.x - three.x, two.y - three.y, two.z - three.z);
        ni = newone.y * newtwo.z - newone.z * newtwo.y;
        nj = newone.z * newtwo.x - newone.x * newtwo.z;
        nk = newone.x * newtwo.y - newone.y * newtwo.x;

//        System.out.println(String.format("normal - testnormal\n%f %f\n%f %f\n%f %f\n", normal.x, testnormal.x, normal.y, testnormal.y, normal.z, testnormal.z));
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