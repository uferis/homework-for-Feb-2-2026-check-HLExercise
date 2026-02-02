import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class TheFileReader {

    public static void main(String[] args) {
        String data = ""; // initialized for efficiency
        Scanner fileReader = null;

        try{
            File readFile = new File("Data");
            fileReader = new Scanner(readFile);

            while(fileReader.hasNextLine()){ // goes through all lines,
                data = fileReader.nextLine();
            }

        } catch (FileNotFoundException e){
            System.out.println("File not found");
        } finally {
            String[] array = data.split(",");
            System.out.println(Arrays.toString(array));
        }
    }
}
