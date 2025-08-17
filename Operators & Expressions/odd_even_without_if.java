import java.util.Scanner;

public class odd_even_without_if {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number ");
        int a = s.nextInt();
        String ans = (a % 2==0)? "Even":"odd";
        System.out.println(ans);
    }
}
