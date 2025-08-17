import java.util.Scanner;

public class occurence {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a String for frequency:");
        String s1 = s.nextLine();
        int [] fre = new int[256];
        for(int i = 0 ; i< s1.length() ; i++) {
            char c = s1.charAt(i);
            fre[c]++;
        }
        for (int i = 0; i < fre.length; i++) {
            if(fre[i]>0){
                System.out.println((char) i + " Occured " + fre[i] + " Times");
            }
        }
    }
}
