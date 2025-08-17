import java.util.Scanner;

public class Reverse_String {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a String to reverse:");
        String s1 = s.nextLine();
        int n = s1.length();
        for(int i = s1.length()-1; i>=0;i--){
            System.out.print(s1.charAt(i));
        }
    }
}
