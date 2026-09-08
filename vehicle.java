public class vehicle {
    String brand;
    int speed ;
    void drive(){
        System.out.println("Vehicle is driving");
    }
}
class car extends vehicle{
    String model;
    void displayCar(){
        System.out.println(model);
        System.out.println(super.brand);
        System.out.println(super.speed);

    }

    public static void main(String[] args) {
        car v1 = new car();
        v1.model= "m8";
        v1.brand="BMW";
        v1.speed=200;
        v1.drive();
        v1.displayCar();

    }
}