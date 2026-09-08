package IOSTREAM.OUTPUTSTREAM;

import java.io.FileOutputStream;
import java.io.IOException;

public class fileoutput {
    public static void main(String[] args) {

        try {
            FileOutputStream fs = new FileOutputStream("C:\\JavaFiles\\test.txt");

            String st = "Learn java program";
            fs.write(st.getBytes());

            fs.close();

            System.out.println("File created successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
