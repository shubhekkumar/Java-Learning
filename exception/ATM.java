package exception;

public class ATM {
    double balance = 10000;
    void withdraw(double amount) throws InsufficientBalanceException{
        if(amount <=0 ){
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        if(amount > balance){
            throw new InsufficientBalanceException ("Insufficient balance");
        }
        balance=balance-amount;
    }

    public static void main(String[] args) {
        ATM a = new ATM();
        try {
            a.withdraw(0);
        }catch (InsufficientBalanceException  e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Transaction completed");
        }
    }
}
