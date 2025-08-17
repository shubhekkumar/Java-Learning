package com.Static;
class test {
    static int x = 10;
    int y = 12;
    void show(){
        System.out.println(x +" "+y);
    }
    static void display(){
        System.out.println(x); // here we can not access the y dute to non static
    }
}
public class StaticMember {
    public static void main(String[] args) {
    test t = new test();
    t.show();
    t.x = 100;
    t.y = 34;
        test t1 = new test();
        t1.show();

    }
}
