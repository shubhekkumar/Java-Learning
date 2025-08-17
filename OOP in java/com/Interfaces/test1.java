package com.Interfaces;
interface test{
    void meth1();
    void meth2();
}
class my implements test{
    public void meth1(){
        System.out.println("my class");
    }
    public void meth2(){
        System.out.println("Meth 2 of my class");
    }
    public void meth3(){
        System.out.println("Meth 3 of class my class");
    }
}

public class test1 {
    public static void main(String[] args) {
        test t = new my() ;
        t.meth1();
        t.meth2();

    }
}
