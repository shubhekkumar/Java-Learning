import java.util.List;

public class map_operation {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        numbers.stream()
                .map(n -> n * 2)
                .forEach(System.out::println);

        System.out.println("num > 2 * by 10");
        numbers.stream()
                .filter(n -> n > 2)
                .map(n -> n * 10)
                .forEach(System.out::println);

        List<String> names = List.of("sam", "john", "alex");
        System.out.println(names);
        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);
        System.out.println("Square ");
        numbers.stream()
                .map(n -> n * n)
                .forEach(System.out::println);
        System.out.println("NUmbers to string");
        numbers.stream()
                .map(n -> "Number: " + n)
                .forEach(System.out::println);

        System.out.println("Filter + map");
        numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 10)
                .forEach(System.out::println);
    }
}
