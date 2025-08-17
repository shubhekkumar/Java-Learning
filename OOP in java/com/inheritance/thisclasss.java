package com.inheritance;
class rectangle{
    int len,bre;
    int x = 10;
    rectangle(int len , int bre){
        this.len = len;
        this.bre = bre;
    }

    void display() {
        System.out.println("Length : "+ this.len);
        System.out.println("Bredth : "+ this.bre);

    }
}
class cuboid extends rectangle{
    int h;
    int x = 20;
    cuboid(int l , int b, int h){
        super(l,b);
        this.h = h;

    }
    void display(){
        System.out.println(super.x);
        System.out.println(x);
    }
}


public class thisclasss {
    public static void main(String[] args) {
        rectangle r1 = new rectangle(10,20);
        r1.display();
        cuboid c1 = new cuboid(10,20,30);
        c1.display();

    }
}
