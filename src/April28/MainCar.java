package April28;

public class MainCar {
    public static void main(String[] args) {
        int x=10;
        Car car = new Car();//object
        car.brand="Ford";
        car.color="Black";
        car.speed=90;
        car.model=2020;
        car.drive();
        car.stop();
        System.out.println(car.currentCarSpeed());
        System.out.println(car.brand);
        System.out.println(car.color);
        System.out.println(car.speed);

    }
}
