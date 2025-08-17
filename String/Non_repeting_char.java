import java.util.Scanner;

public class Non_repeting_char {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a String for frequency:");
        String s1 = s.nextLine();
        int [] fre = new int[256];
        char ans = '_';
        for(int i = 0 ; i< s1.length() ; i++) {
            char c = s1.charAt(i);
            fre[c]++;
        }

        for(int i = 0; i< s1.length();i++){
            if(fre[s1.charAt(i)] == 1){
                ans = s1.charAt(i);
                break;
            }else
                ans = '_';
        }
        System.out.println(ans);
    }
}
