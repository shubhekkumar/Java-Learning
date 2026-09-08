package IOSTREAM.PRACTICE;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class COPYFILES {
    public static void main(String[] args) throws Exception{
        System.out.println(System.getProperty("user.dir"));
        FileInputStream a= new FileInputStream("src/IOSTREAM/PRACTICE/s1.txt");
        FileOutputStream b= new FileOutputStream("src/IOSTREAM/PRACTICE/s2.txt");
        int c ;
        while ((c= a.read())!=-1){
            if(c>= 65 && c <=120) b.write(c+32);
            else b.write(c);
        }
        a.close();
        b.close();
    }
}
