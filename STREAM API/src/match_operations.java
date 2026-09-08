import java.util.List;

public class match_operations {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);
        System.out.println("ANy match");
        boolean result = numbers.stream()
                .anyMatch(n -> n > 40);

        System.out.println(result);
        System.out.println("ALl match");
        boolean result1 = numbers.stream()
                .allMatch(n -> n > 5);

        System.out.println(result1);
        System.out.println("None match");
        boolean result2 = numbers.stream()
                .noneMatch(n -> n < 0);

        System.out.println(result2);
    }
}
