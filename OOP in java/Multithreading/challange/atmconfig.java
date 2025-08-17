package Multithreading.challange;
class ATM{
    synchronized public void checkBal(String name){
        System.out.print(name + " Checking ");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Balance");
    }
    synchronized public void withdraw(String name , int amount){
        System.out.println(name + " withdrawing");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(amount);
    }
}
class Coustomer extends Thread {
    ATM atm;
    String name;
    int amount;
    Coustomer(String n , ATM a, int amt){
        name = n;
        atm = a;
        amount = amt;
    }
    public void run(){
        useAtm();
    }
    public void useAtm(){
        atm.checkBal(name);
        atm.withdraw(name,amount);
    }

}

public class atmconfig {
    public static void main(String[] args) {
    ATM a = new ATM();
    Coustomer c = new Coustomer("Shubhek ",a , 100);

        Coustomer c1 = new Coustomer("Shivanshu ",a , 500);
    c.useAtm();
    c1.useAtm();
    }
}
