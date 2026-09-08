package multithreading;

public class MYthread extends Thread {
    public void run(){
        int i = 0;
        while (true){
            System.out.println(i +"Hello");
            i++;
        }
    }
}
class test{
    public static void main(String[] args) {
        MYthread a = new MYthread();
        a.start();
        int i = 0;
        while (true){
            System.out.println(i +"World");
            i++;
        }
    }
}
