package IOSTREAM.INPUTSTREAM;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class filereader {
    public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("C:\\JavaFiles\\test.txt");
        int x;
        while ((x = fr.read())!=-1){
            System.out.println((char)x);
        }
    }
}
