public class Employee {
    String name;
    Double salary;
    void displayEmp(){
        System.out.println(name);
        System.out.println(salary);
    }
    void work(){
        System.out.println("Employee is working");
    }
}
class developer extends Employee{
    String lang;
    void displaydev(){
        System.out.println(name);
        System.out.println(salary);
        System.out.println(lang);
    }
    @Override
    void work(){
        System.out.println("Developer is coding");
    }

    public static void main(String[] args) {
        developer d = new developer();

        d.name="SAM";
        d.salary =2345.434;
        d.lang= "java";
        d.displayEmp();
        d.displaydev();
        d.work();
        Employee e = new developer();
        e.work();

    }
}

