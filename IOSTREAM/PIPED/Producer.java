package IOSTREAM.PIPED;


import java.io.*;

public class Producer extends Thread {
    OutputStream os;
    public Producer(OutputStream o){
        os = o;
    }
    public void run(){
        int count =1;
        while(true){
            try {
                os.write(count);
                os.flush();
                System.out.println("Producrer "+ count);
                System.out.flush();
                Thread.sleep(10);
                count++;
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }

    public static void main(String[] args) throws Exception {
        PipedInputStream pis = new PipedInputStream();
        PipedOutputStream pos = new PipedOutputStream();
        pos.connect(pis);
        Producer p = new Producer(pos);
        Consumer c = new Consumer(pis);
        p.start();
        c.start();
    }
}
class Consumer extends Thread {
    InputStream is;
    public Consumer(InputStream i){
        is = i;
    }
    public void run(){
        int x;
        while(true){
            try {
                x = is.read();
                System.out.println("Consumer "+ x);
                System.out.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
}