package exception;

public class bankacc {
    private String accountNumber;
    private double balance;

    bankacc(String accountNumber, double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;

    }
    public void deposite(double amount){
        if(amount <=0){
            throw new IllegalArgumentException("Invalid deposite amount");
        }
        balance += amount;

        System.out.println("Deposit successful: " + amount);
        System.out.println("Current balance: " + balance);
    }
    public void withdraw(double amount) throws InsufficientBalanceException{
        if(amount <=0){
            throw new IllegalArgumentException("Invalid withdraw amount");
        }
        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient balance");
        }
        balance -= amount;

        System.out.println("Withdraw successful: " + amount);
        System.out.println("Current balance: " + balance);
    }
    public double getBalance(){
        return balance;
    }

    public static void main(String[] args) {
        bankacc a = new bankacc("ACC01",100000);
        System.out.println("current balance:"+ a.getBalance());
        try {
            a.deposite(5000);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Transaction completed\n");
        }
        try {
            a.withdraw(3000);
        }catch (InsufficientBalanceException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Transaction completed\n");
        }

        try {
            a.withdraw(50000);
        }catch (InsufficientBalanceException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Transaction completed\n");
        }

        try {
            a.deposite(-5000);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Transaction completed\n");
        }


        try {
            a.withdraw(500000);
        }catch (InsufficientBalanceException | IllegalArgumentException e){
            System.out.println(e.getMessage() + "withdraw amount : 500000");
        }finally {
            System.out.println("Transaction completed\n");
        }

        System.out.println("Final balance : "+ a.getBalance());
    }
}
