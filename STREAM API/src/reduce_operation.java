import java.util.List;

public class reduce_operation {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40,50);

        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println(sum);
//        working of this
//        initial = 0
//
//        0 + 10 = 10
//        10 + 20 = 30
//        30 + 30 = 60
//        60 + 40 = 100
        System.out.println("product");
        int product = numbers.stream()
                .reduce(1, (a, b) -> a * b);

        System.out.println(product);

        System.out.println("Maximum");
        int max = numbers.stream()
                .reduce(Integer.MIN_VALUE, (a, b) -> a > b ? a : b);
        System.out.println(max);
        int max2 = numbers.stream()
                .max(Integer::compareTo)
                .orElse(0);
        System.out.println("another method for max"+max2);

        System.out.println("Filter map and reduce combined");
        int sum1 = numbers.stream()
                .filter(n -> n % 2 == 0)
                .reduce(0, (a, b) -> a + b);

        System.out.println(sum1);
    }
}
