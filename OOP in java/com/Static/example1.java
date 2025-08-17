package com.Static;

public class example1 {

    static {
        System.out.println("Block 1");
    }

    public static void main(String[] args) {
        System.out.println("main");
    }
    static {
        System.out.println("block 2");
    }
}
