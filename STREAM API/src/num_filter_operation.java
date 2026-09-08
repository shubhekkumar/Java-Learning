import java.util.List;

public class num_filter_operation {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(
                5, 10, 15, 20, 25, 30, 35, 40
        );
        System.out.println("NUmbers Greater than 20");
        numbers.stream()
                .filter(n -> n > 20)
                .forEach(System.out::println);

        System.out.println("even Numbers");
        numbers.stream()
                .filter(n -> n%2==0)
                .forEach(System.out::println);
        System.out.println("NUmbers btw 10 and 30");
        numbers.stream()
                .filter(n -> n > 10 && n<30)
                .forEach(System.out::println);
        System.out.println("NUmbers Greater than 15 and divisible by 5");
        numbers.stream()
                .filter(n -> n > 15 && n%5==0)
                .forEach(System.out::println);
    }
}
