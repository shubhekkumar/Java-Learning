import java.util.Scanner;
public class check_num_of_perfectSQ {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter number of element : ");
        int x = s.nextInt();
        int[] arr = new int[x];
        for (int i = 0; i <x; i++) {
            arr[i] = s.nextInt();
        }
        int count = 0;
        for(int bill : arr) {
            int sq = (int) Math.sqrt(bill);
            if(sq * sq == bill){
                count ++;
            }
        }
        System.out.println(count);
    }
}
