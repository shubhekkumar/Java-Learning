package com.Abstract;

abstract class Hospital{
    abstract void emergency();
    abstract void appointment();
    abstract void admit();
    abstract void billing();

}
class myHospital extends Hospital{
    myHospital(){

    }

    @Override
    void emergency() {
        System.out.println("Emergency time");
    }

    @Override
    void appointment() {
        System.out.println("Appointed");
    }

    @Override
    void admit() {
        System.out.println("Admitted");
    }

    @Override
    void billing() {
        System.out.println("Billed");
    }
}

public class example1 {
    public static void main(String[] args) {
        Hospital h = new myHospital();
        h.emergency();
        h.admit();
        h.appointment();
        h.billing();
    }
}
