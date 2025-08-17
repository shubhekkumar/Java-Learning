import java.util.Scanner;

public class remove_White_Space {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a String to check white space:");
        String s1 = s.nextLine();
        int space = 0 ;
        for(int i = 0 ; i< s1.length() ; i++){
            char c = s1.charAt(i);
            if(c == ' '){
                space++;
            }
        }
        System.out.println(space);
    }
}
