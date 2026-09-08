import java.util.List;

public class ex1 {
    public static void main(String[] args) {
        List<String> names = List.of(
                "Sam",
                "John",
                "Alex",
                "Rahul",
                "Amit"
        );

        names.stream()
                .filter(name -> name.length() > 4)
                .forEach(name -> System.out.println(name));

        List<Integer> numbers = List.of(10, 20, 30, 40);

        numbers.stream()
                .filter(n -> n > 20)
                .forEach(System.out::println);
        System.out.println("num btw 20 and 30");
        numbers.stream()
                .filter(n -> n > 10 && n < 30)

                .forEach(System.out::println);
    }
}
