package com.Abstract;

abstract class Super{
    public Super(){
        System.out.println("Super Constructor");
    }
    public void meth1(){
        System.out.println("Meth1 of super");
    }
     abstract public void meth2();
}
class sub extends Super{
    @Override
    public void meth2(){
        System.out.println("Sub class Meth2");
    }
}
public class absexample {
    public static void main(String[] args) {
        Super s = new sub();
        s.meth1();
        s.meth2();
        s.meth1();

    }
}
