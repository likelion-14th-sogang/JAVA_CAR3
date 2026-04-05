import Electronics.Cars.*;

public class Main {
    public static void main(String[] args) {

        Car myCar = new Car("Hyundai");
        myCar.accelerate();
        myCar.isChargeable();

        CarInterface ci = new Car("Kia");
        ci.accelerate();
        ci.isChargeable();


    }
}