package com.Exceptions;

public class unchecked {
    static void fun1(){
        try{
            System.out.println(10/0);
        }
        catch (Exception e)
        {
            System.out.println(e);
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        fun1();
    }
}
