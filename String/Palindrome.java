import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a String to chec palindrome:");
        String s1 = s.nextLine();
        boolean ispal = true;
        for(int i = 0 ; i< s1.length()/2 ; i++){
            if(s1.charAt(i) == s1.charAt(s1.length()-i-1)){
                ispal = true;
            }else ispal = false;
        }
        System.out.println(ispal);
    }
}
