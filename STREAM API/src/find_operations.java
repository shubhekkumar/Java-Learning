import java.util.List;
import java.util.Optional;

public class find_operations {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

        Optional<Integer> result = numbers.stream()
                .findFirst();

        System.out.println(result.get());
        Optional<Integer> result1 = numbers.stream()
                .filter(n -> n > 25)
                .findFirst();

        System.out.println(result1.get());

        Optional<Integer> result2 = numbers.stream()
                .filter(n -> n > 100)
                .findFirst();
        System.out.println(result2);
        System.out.println("Find any ");
        Optional<Integer> result3 = numbers.stream()
                .findAny();

        System.out.println(result3.get());
    }
}
