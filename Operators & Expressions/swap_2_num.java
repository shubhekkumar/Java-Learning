import java.util.Scanner;

public class swap_2_num {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter first number ");
        int a = s.nextInt();

        System.out.println("Enter Second number ");
        int b = s.nextInt();
// USING XOR operatoer
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After Swapping:"+a+" "+b);

// USING TEMP VARIABLE
        int temp = a;
            a = b;
            b = temp;
        System.out.println("After Swapping:"+a+" "+b);

// USSING ADDITION AND SUBTRACTION
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After Swapping:"+a+" "+b);

// USING MULTIPLY AND DIVIDE 2ND NUMBER SHOULD NOT BE 0
        a = a*b;
        b = a/b;
        a = a/b;
        System.out.println("After Swapping:"+a+" "+b);

// BY ADVANTAGE OF RIGHT TO LEFT WORKING
        b = a + b - (a = b);
        System.out.println("After Swapping:"+a+" "+b);
    }
}
