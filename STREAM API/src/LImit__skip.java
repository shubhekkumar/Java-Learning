import java.util.List;

public class LImit__skip {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);
        System.out.println("LImit use");
        numbers.stream()
                .limit(3)
                .forEach(System.out::println);
        System.out.println("Skip use ");
        numbers.stream()
                .skip(2)
                .forEach(System.out::println);
        System.out.println("Combine both");
        numbers.stream()
                .skip(2)
                .limit(2)
                .forEach(System.out::println);
        System.out.println("With filter and sorted");
        numbers.stream()
                .filter(n -> n > 10)
                .sorted()
                .skip(1)
                .limit(2)
                .forEach(System.out::println);
    }
}
