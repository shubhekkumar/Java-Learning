import java.util.Scanner;

public class max_of_3_using_ternary {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter 3  number ");
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
//        if(a>b && a>c){
//            System.out.println(a+" is greater");
//        }else if(b>a && b>c){
//            System.out.println(b+" is Greater");
//        }else
//            System.out.println(c+" is Greater");

        int x  = (a>b)? (a>c ? a:c):(b>c?b:c);
        System.out.println(x);
    }
}
