import java.util.List;

public class sorted_operation {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(50, 10, 40, 20, 30,43,43,10,30);

        numbers.stream()
                .sorted()
                .forEach(System.out::println);
        System.out.println("Distinct element");
        numbers.stream()
                .distinct()
                .forEach(System.out::println);
        System.out.println("sorted + distinct");
        numbers.stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);

        List<Employee> employees = List.of(
                new Employee("Sam", 50000),
                new Employee("John", 30000),
                new Employee("Alex", 70000),
                new Employee("Rahul", 30000)
        );
        System.out.println("sort employee by salary");
        employees.stream()
                .map(e -> e.salary)
                .sorted()
                .forEach(System.out::println);
        System.out.println("remove duplicate salary");
        employees.stream()
                .map(e -> e.salary)
                .distinct()
                .sorted()
                .forEach(System.out::println);
    }
}
