package com.overriding;

class Super{
    public void Display(){
        System.out.println("this is parent class");
    }
}
class sub extends Super {

    public void Display(){
        System.out.println("This is child class");
    }
}

public class override {
    public static void main(String[] args) {
        Super s = new sub();
        s.Display();
        sub s1 = new sub();
        s1.Display();
        s.Display();
    }
}
