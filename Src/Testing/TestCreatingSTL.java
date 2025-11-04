package Testing;

import ToSTL.ToSTL;
import ToSTL.Vertex;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


/**
 * Creates an STL block.
 * TODO: Maaaaybe automate testing lol.
 */
public class TestCreatingSTL {

    public static void main(String[] args) {
        new TestCreatingSTL();
    }

    public TestCreatingSTL() {
//        testTriangle();
//        testBaseSquare();
//        testTopSquare();
//        testTwoxTwoImage();
        testToSTL();
    }

    private void testToSTL() {
        String image = "img.txt";
        String output = "test.stl";
        new ToSTL(null, null, false);
    }

    /**
     * Basic image. 2x2.
     */
    private void testTwoxTwoImage() {
        String imagename = "ToSTL/img.png";
        ToSTL stlCon = new ToSTL(imagename, null,false); //con = converter
        try (FileWriter writer = new FileWriter("test.stl")){
            writer.write("solid TEST\n"); //starting text

            BufferedImage image = ImageIO.read(this.getClass().getResource(imagename));

            int length = image.getHeight();
            int width = image.getWidth();

            stlCon.makebase(writer, length, width);
            stlCon.makeumbrella(writer, image, length, width);

            writer.write("endsolid TEST\n");
        } catch (IOException e){
            System.out.println("Error writing to stl file");
        }
    }

    private void testTopSquare() {
        String imagename = "twoxtwo.png";
        ToSTL stlCon = new ToSTL(imagename, null,false); //con = converter
        try (FileWriter writer = new FileWriter("testUnbrella.stl")){
            File stlFile = new File("stltest.stl");
            writer.write("solid TEST Umbrella\n"); //starting text

            BufferedImage image = ImageIO.read(this.getClass().getResource(".png"));

            stlCon.makeumbrella(writer, image, image.getWidth(), image.getHeight());

            writer.write("endsolid TEST Umbrella\n");
        } catch (IOException e){
            System.out.println("Error writing to stl file");
        } catch (IllegalArgumentException a) {
            System.out.println("Some other problem help\n" + a.getMessage());
        }
    }



    /**
     * Should look something like this:
     *
     *solid TEST Triangle
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 0.000000 0.000000 0.000000
     * vertex 0.333333 0.333333 0.000000
     * vertex 0.000000 0.333333 0.000000
     * endloop
     * endfacet
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 0.000000 0.000000 0.000000
     * vertex 0.333333 0.000000 0.000000
     * vertex 0.333333 0.333333 0.000000
     * endloop
     * endfacet
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 0.333333 0.000000 0.000000
     * vertex 0.666667 0.333333 0.000000
     * vertex 0.333333 0.333333 0.000000
     * endloop
     * endfacet
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 0.333333 0.000000 0.000000
     * vertex 0.666667 0.000000 0.000000
     * vertex 0.666667 0.333333 0.000000
     * endloop
     * endfacet
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 0.000000 0.333333 0.000000
     * vertex 0.333333 0.666667 0.000000
     * vertex 0.000000 0.666667 0.000000
     * endloop
     * endfacet
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 0.000000 0.333333 0.000000
     * vertex 0.333333 0.333333 0.000000
     * vertex 0.333333 0.666667 0.000000
     * endloop
     * endfacet
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 0.333333 0.333333 0.000000
     * vertex 0.666667 0.666667 0.000000
     * vertex 0.333333 0.666667 0.000000
     * endloop
     * endfacet
     * facet normal 0.000000 0.000000 -1.000000
     * outer loop
     * vertex 0.333333 0.333333 0.000000
     * vertex 0.666667 0.333333 0.000000
     * vertex 0.666667 0.666667 0.000000
     * endloop
     * endfacet
     * endsolid TEST Triangle
     */
    private void testBaseSquare() {
        ToSTL stlCon = new ToSTL(null, null, false); //con = converter
        try (FileWriter writer = new FileWriter("testBase.stl")){
            File stlFile = new File("stltest.stl");
            writer.write("solid TEST BaseSquare\n"); //starting text

            stlCon.makebase(writer, 3, 3);

            writer.write("endsolid TEST BaseSquare\n");
        } catch (IOException e){
            System.out.println("Error writing to stl file");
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
    public void testTriangle() {
        ToSTL stlCon = new ToSTL(null, null,false); //con = converter
        try (FileWriter writer = new FileWriter("testTriangle.stl")){
            File stlFile = new File("stltest.stl");
            writer.write("solid TEST Triangle\n"); //starting text

            Vertex a = new Vertex(0, 0, 0);
            Vertex b = new Vertex(1, 0, 0);
            Vertex c = new Vertex(0, 0, 1);
            Vertex d = new Vertex(0, 1, 0);

            stlCon.createTriangle(writer, a, b, c);
            stlCon.createTriangle(writer, b, d, c);
            stlCon.createTriangle(writer, d, a, c);
            stlCon.createTriangle(writer, b, a, d);


            writer.write("endsolid TEST Triangle\n");
        } catch (IOException e){
            System.out.println("Error writing to stl file");
        }
    }


}
