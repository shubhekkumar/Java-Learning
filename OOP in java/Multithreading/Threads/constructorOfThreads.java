package Multithreading.Threads;
class myrun implements Runnable{
    public void run(){

    }
}
public class constructorOfThreads {
    public static void main(String[] args) throws Exception{
            Thread t = new Thread(new myrun(), "my name");

    }
}

