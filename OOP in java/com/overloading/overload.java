package com.overloading;

class Test{
    public int max(int a , int b){
        return a>b?a:b;
    }
    public int max(int a , int b,int c){
        if(a>b && a>c){
            return a;
        } else if (b>c) {
            return b;
        }
        return c;
    }
}
public class overload {
    public static void main(String[] args) {
        Test t = new Test();
        t.max(23,25);
        t.max(20,25,65);
        System.out.println();
    }
}
