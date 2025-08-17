package Multithreading.Threads;

class Mythreads extends Thread{
    public  Mythreads (String name){
        super(name);
    }
    public void run()
    {
        int count = 1;
        while (true) {
            System.out.println(count++ +"Mythread");

//            try {
//                Thread.sleep(100);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
        }
    }


}
public class sleepMethod {
    public static void main(String[] args) throws Exception {
    Mythreads t = new Mythreads("My thread1");
    t.setDaemon(true);
    t.start();
//    Thread mainThread = Thread.currentThread();
//    mainThread.join();
        int count = 1;
        while (true) {
            System.out.println(count++ + "Main");
//            Thread.yield();
        }
    //Thread.sleep(100);
    //t.interrupt();
    }
}
