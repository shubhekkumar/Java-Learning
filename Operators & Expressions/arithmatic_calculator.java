import java.util.Scanner;

public class arithmatic_calculator {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Enter first number ");
        int a = s.nextInt();

        System.out.println("Enter Second number ");
        int b = s.nextInt();
        char operator;
        System.out.println("Enter an operator: +,-,*,/,%");
        operator = s.next().charAt(0);
        switch (operator){
            case '+' :
                System.out.println(a+b);
                break;

            case '-':
                System.out.println(a-b);
                break;
            case '*':
                System.out.println(a*b);
                break;
            case '/':
                if(b!=0) {
                    System.out.println(a / b);
                    break;
                }else
                    System.out.println("Error division by 0 detected");
            case '%':
                System.out.println(a%b);
                break;

            default:
                System.out.println("Invalid operator");
        }


    }
}
