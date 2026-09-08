public class Employees {

    private String name;
    private double salary;

    Employees(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public static void main(String[] args) {

        Workable w1 = new Dev("Shubhek", 20333);
        Workable w2 = new Tester("SAM", 342335);

        w1.work();
        w2.work();
    }
}

class Dev extends Employees implements Workable {

    Dev(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void work() {
        System.out.println("Developer is coding");
    }
}

class Tester extends Employees implements Workable {

    Tester(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void work() {
        System.out.println("Tester is testing");
    }
}

interface Workable {
    void work();
}