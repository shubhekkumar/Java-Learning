import java.util.Scanner;

public class power_of_2 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter first number ");
        int a = s.nextInt();
        int ans = (int)(Math.log(a)/Math.log(2));

        if(Math.pow(2,ans) == a){
            System.out.println("yes power of 2 ");
        }else
            System.out.println("No");

        System.out.println("Enter sec number ");

        int n = s.nextInt();
        if (isPowerofTwo(n)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
    static boolean isPowerofTwo(int n) {
        if (n <= 0)
            return false;

        while (n > 1) {
            if (n % 2 != 0)
                return false;
            n = n / 2;
        }
        return true;
    }
}
