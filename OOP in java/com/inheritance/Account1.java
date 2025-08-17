package com.inheritance;
class account {
    int account_no;
    String name;
    String address;
    int phone;
    int DOB;
    String email;
    int balance;
    public int amount;

    public int getAccount_no() {
        return account_no;
    }

    public void setAccount_no(int account_no) {
        this.account_no = account_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }


    public int getPhone() {
        return phone;
    }


    public int getDOB() {
        return DOB;
    }

    public String getEmail() {
        return email;
    }

    public int getBalance() {
        return balance;
    }

    public void Deposite(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited : "+amount+ " \nUpdated balance:" + balance);
        } else
            System.out.println("Invalid amount");
    }

    public void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdraw : "+amount+"\nUpdated balance: " + balance);
        }
        else {
            System.out.println("Enter valid amount to withdraw . \nYour balance is "+balance);
        }
    }
}
public class Account1 {
    public static void main(String[] args) {
        account ac = new account();
        ac.setAccount_no(117010210);
        ac.setName("shubhek");
        ac.Deposite(500);
        ac.withdraw(200);
        ac.Deposite(1000);
        ac.withdraw(1300);
        System.out.println(ac.getBalance());
    }
}
