import java.util.Scanner;

public class count_vowel_constant {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a String :");
        String s1 = s.nextLine().toLowerCase();
        int v = 0, co = 0;
        for(int i = 0 ; i< s1.length() ; i++){
            char c = s1.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
                v++;
            }else co++;
        }
        System.out.println("Vowels: " + v);
        System.out.println("Consonants: " + co);
    }
}
