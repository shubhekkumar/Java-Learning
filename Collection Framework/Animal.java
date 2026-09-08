abstract class Animal {
abstract void sound();
    void eat(){
        System.out.println("Animal is eating");
    }

    public static void main(String[] args) {
        Animal a1 = new dog();
        Animal a2 = new cat();
        a1.sound();
        a1.eat();
        a2.sound();
        a2.eat();
    }
}

class dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog Barks");
    }
}
class cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat meows");
    }
}

