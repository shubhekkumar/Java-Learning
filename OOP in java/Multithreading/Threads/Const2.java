package Multithreading.Threads;


class mythread extends Thread{
    public mythread(String name){
        super(name);
        setPriority(Thread.MAX_PRIORITY);
    }
}
public class Const2 {
    public static void main(String[] args) {
        mythread t = new mythread("My Thread 1");
        System.out.println("ID "+t.getId());
        System.out.println("Name"+ t.getName());
        System.out.println("priority :"+t.getPriority());
        System.out.println("State :"+ t.getState());
    }
}
