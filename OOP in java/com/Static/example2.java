package com.Static;
class test1 {
     static {
         System.out.println("sam1");
     }
     static {
         System.out.println("Sam2");
     }
}
public class example2 {
    public static void main(String[] args) {
        test1 s = new test1(); // after creating object we call the test class so static block is executed
        System.out.println("Main");
    }
}
