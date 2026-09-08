package multithreading;

public class test2 implements Runnable{
    public void run(){
        int i = 0;
        while (true){
            System.out.println(i +"Hello");
            i++;
        }
    }

    public static void main(String[] args) {
        test2 te = new test2();
        Thread t1 = new Thread(te);
        t1.start();
        int i = 0;
        while (true){
            System.out.println(i +"World");
            i++;
        }
    }

}
