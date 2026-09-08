package multithreading.threadconstructors;

class myrun extends Thread {
    public myrun(String name) {
        super(name);
    }
}
public class threadtest{
    public static void main(String[] args) {
        myrun m= new myrun("THread 1");

        System.out.println(m.getId());
        m.start();
        System.out.println(m.getState());
        System.out.println(m.getPriority());
        System.out.println(m.getName());
        System.out.println(m.isAlive());

    }
}
