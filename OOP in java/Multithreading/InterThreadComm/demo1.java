package Multithreading.InterThreadComm;

class mydata1{
    int value =0;
    boolean flag = true;
    synchronized public void set(int v){
        while (flag != true){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        value = v;
        flag = false;
        notify();
    }
    synchronized public int get(){
    int x = 0;
        while (flag != false){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    x = value;
    flag = true;
    notify();
    return x;
    }

}
class consumer extends Thread{
    mydata1 data;
    public consumer(mydata1 d) {
        data = d;
    }

    public void run() {
        int value;
        while (true) {
            value = data.get();
            System.out.println("Consumer : " + value);
        }
    }

}
class Producer extends Thread {
    public mydata1 data;
    Producer(mydata1 d){
        data = d;
    }
    public void run(){
        int count = 1;
        while (true) {
            data.set(count);
            System.out.println("Producer : "+ count);
            count++;
        }
    }
}
public class demo1 {
    public static void main(String[] args) {
    mydata1 data = new mydata1();
    Producer p = new Producer(data);
    consumer c = new consumer(data);
    p.start();
    c.start();

    }
}