package Multithreading.synchronize;
class mydata {
    synchronized public void display(String str){
        for(int i = 0 ; i< str.length();i++){
            System.out.println(str.charAt(i));

        }
    }
}
class myThread1 extends Thread {
    mydata d;
    public myThread1(mydata dat){
        this.d = dat;
    }
    public void run(){
        d.display("hello world ");
    }
}
class myThread2 extends Thread {
    mydata d;
    public myThread2(mydata dat){
        this.d = dat;
    }
    public void run(){
        d.display("Welcome ");
    }
}
public class demo {
    public static void main(String[] args) {
        mydata d = new mydata();
        myThread1 t1 = new myThread1(d);
        myThread2 t2 = new myThread2(d);
        t1.start();
        t2.start();


    }
}
