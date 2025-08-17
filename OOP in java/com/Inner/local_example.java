package com.Inner;
class outer1{
    public void display(){
        class inner1{
            public void show(){
                System.out.println("hello");
            }
        }
        inner1 i = new inner1();
//        i.show();
        new inner1().show();   // this is anonymous object
    }
}
public class local_example {
    public static void main(String[] args) {
        outer1 ou = new outer1();
        ou.display();
    }
}
