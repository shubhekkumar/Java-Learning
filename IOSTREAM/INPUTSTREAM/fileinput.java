package IOSTREAM.INPUTSTREAM;

import java.io.FileInputStream;

public class fileinput {

    public static void main(String[] args) throws Exception {
        FileInputStream fi = new FileInputStream("C:\\JavaFiles\\test.txt");

        byte b[] = new byte[fi.available()];
        fi.read(b);
        String st = new String(b);
        System.out.println(st);
    }
}
