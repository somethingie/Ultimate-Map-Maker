package ToSTL;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


/**
 * This class will be used to transform images to .stl files.
 */
public class ToSTL {

    static final String inputfilename = "equidistent.png";
    static String outputfilename = "stl.stl";
    File outputfile;

    public static void main(String[] args) {
        ToSTL obj = new ToSTL();
        obj.transform(inputfilename);
    }

    /**
     * Function that does the transformation.
     * @param inputfilename name of the file to be transformed.
     */
    private void transform(String inputfilename) {
        try (FileWriter writer = new FileWriter(outputfilename)){
            outputfile = new File(outputfilename);
            writer.write("solid SUPER MAP MAKER\n"); //starting text

            //read png
            //calculate pixel placement
            //put in a file.

            writer.write("endsolid SUPER MAP MAKER");
        } catch (IOException e){
            System.out.println("Error writing to stl file");
        }
    }

    public void takeImage(String inputfilename) {
    }



    public void createTriangle(FileWriter writer, Vertex normal, Vertex one, Vertex two, Vertex three) throws IOException {
        //normalvector should point away from 0.5, 0.5, 0.001. Not x, y, nor z may be closing in on that.
        float ni, nj, nk;
        ni = normal.x; nj = normal.y; nk = normal.z; // placeholder. I think we should be able to calculate this. Since we know the direction.
        writer.write(String.format("facet normal %f %f %f\n", ni, nj, nk));
        writer.write("outer loop\n");

        writer.write(String.format("vertex %f %f %f\n", one.x, one.y, one.z));
        writer.write(String.format("vertex %f %f %f\n", two.x, two.y, two.z));
        writer.write(String.format("vertex %f %f %f\n", three.x, three.y, three.z));

        writer.write("endloop\n");
        writer.write("endfacet\n");
    }

}