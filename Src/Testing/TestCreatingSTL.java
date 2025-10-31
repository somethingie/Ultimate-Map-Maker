package Testing;

import ToSTL.ToSTL;
import ToSTL.Vertex;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.Component;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;


/**
 * Creates an STL block.
 */
public class TestCreatingSTL {
    ToSTL stlCon; //con = converter

    public static void main(String[] args) {
        new TestCreatingSTL();
    }

    public TestCreatingSTL() {
        stlCon = new ToSTL();
//        TestTriangle();
        TestImageWithSquare();
    }

    /**
     * Creates a cube based on a 2x2 white png.
     * Important fact.
     * - It is 2x2. So every pixel is a corner
     * - It is all the same colour, so all sides are rectangles
     */
    private void TestImageWithSquare() {
        try {
            // get the BufferedImage, using the ImageIO class
            BufferedImage image = ImageIO.read(this.getClass().getResource("TestPicture.png"));

            int w = image.getWidth();
            int h = image.getHeight();
            System.out.println("width, height: " + w + ", " + h);

            for (int i = 0; i < h; i++) {
                for (int j = 0; j < w; j++) {
                    System.out.println("x,y: " + j + ", " + i);
                    int pixel = image.getRGB(j, i);


                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }


    /**
     * Make the simplest triangle structure possible.
     * The result at the moment of writing will open into blender.

     * solid TEST Triangle
     * facet normal 0.000000 -1.000000 0.000000
     * outer loop
     * vertex 0.000000 0.000000 0.000000
     * vertex 1.000000 0.000000 0.000000
     * vertex 0.000000 0.000000 1.000000
     * endloop
     * endfacet
     * facet normal 1.000000 1.000000 1.000000
     * outer loop
     * vertex 1.000000 0.000000 0.000000
     * vertex 0.000000 1.000000 0.000000
     * vertex 0.000000 0.000000 1.000000
     * endloop
     * endfacet
     * facet normal -1.000000 0.000000 0.000000
     * outer loop
     * vertex 0.000000 1.000000 0.000000
     * vertex 0.000000 0.000000 0.000000
     * vertex 0.000000 0.000000 1.000000
     * endloop
     * endfacet
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 1.000000 0.000000 0.000000
     * vertex 0.000000 0.000000 0.000000
     * vertex 0.000000 1.000000 0.000000
     * endloop
     * endfacet
     * endsolid TEST Triangle
     */
    public void TestTriangle() {
        ToSTL stlCon = new ToSTL(); //con = converter
        try (FileWriter writer = new FileWriter("stltest.stl")){
            File stlFile = new File("stltest.stl");
            writer.write("solid TEST Triangle\n"); //starting text

            Vertex a = new Vertex(0, 0, 0);
            Vertex b = new Vertex(1, 0, 0);
            Vertex c = new Vertex(0, 0, 1);
            Vertex d = new Vertex(0, 1, 0);

            Vertex normal = new Vertex(0, -1, 0);
            stlCon.createTriangle(writer, normal , a, b, c);
            normal = new Vertex(1, 1, 1);
            stlCon.createTriangle(writer, normal , b, d, c);
            normal = new Vertex(-1, 0, 0);
            stlCon.createTriangle(writer, normal, d, a, c);
            normal = new Vertex(0, 0, -1);
            stlCon.createTriangle(writer, normal, b, a, d);


            writer.write("endsolid TEST Triangle\n");
        } catch (IOException e){
            System.out.println("Error writing to stl file");
        }
    }


}
