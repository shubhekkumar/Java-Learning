import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class collectoperation {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);
        List<Integer> result = numbers.stream()
                .filter(n -> n > 20)
                .collect(Collectors.toList());
        System.out.println(result);
        System.out.println("Using set in list for uniqueness");
        Set<Integer> result1 = numbers.stream()
                 .collect(Collectors.toSet());

        System.out.println(result1);

        List<String> names = List.of("sam", "john", "alex");
        List<String> upperNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("In capital"+upperNames);

        List<Integer> result3 = numbers.stream()
                .filter(n -> n > 20)
                .toList(); // instead of .collect(Collectors.toList());
        System.out.println("MOdern way "+result3);
    }
}
