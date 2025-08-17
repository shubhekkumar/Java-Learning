package com.Inner;

class outer{
    int x = 10;
    class inner{
        int y = 12;
        public void innerDisplay(){
            System.out.println("x : "+ x);
        }
    }
    void outerDisplay(){
        inner i = new inner();
        i.innerDisplay();
        System.out.println(i.y);
    }

}
public class InnerExample {
    public static void main(String[] args) {


        outer o = new outer();
        o.outerDisplay();
        outer.inner oi = new outer().new inner();
        oi.innerDisplay();
    }
}