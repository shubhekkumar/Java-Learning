package com.dynamicmethdispatch;

class Super{
    public void meth1(){
        System.out.println("Super meth1");
    }
    public void meth2(){
        System.out.println("Super meth2");
    }

}
class sub extends Super{
    public void meth2(){
        System.out.println("Sub meth2");
    }
    public void meth3(){
        System.out.println("Sub meth3");
    }
}
public class dynamicdispatch {
    public static void main(String[] args) {
        sub s = new sub(); 
        s.meth1();
        s.meth2();
        s.meth3();
    }
}
