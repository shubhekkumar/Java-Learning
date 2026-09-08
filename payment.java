interface payment {
    void pay(double amount);

    public static void main(String[] args) {
        payment p1 = new UPI();
        payment p2 = new cash();
        payment p3 = new creditcard();
        p1.pay(500);
        p3.pay(500);
        p2.pay(500);
    }
}

class UPI implements payment{
    public void pay(double amount){
        System.out.println("Paid 500 using UPI");
    }
}
class creditcard implements payment {
    public void pay(double amount){
        System.out.println("Paid using credit card");
    }
}
class cash implements payment {
    public void pay(double amount){
        System.out.println("Paid using cash");
    }
}
