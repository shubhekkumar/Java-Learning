import java.util.List;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Sam", 50000),
                new Employee("John", 30000),
                new Employee("Alex", 70000)
        );
        employees.stream()
                .filter(e -> e.salary > 40000)
                .forEach(e -> System.out.println(e.name +" "+e.salary));
        System.out.println("--------------------");
        employees.stream()
                .filter(e -> e.salary > 30000)
                .filter(e -> e.name.startsWith("A"))
                .forEach(e -> System.out.println(e.name));
    }
}