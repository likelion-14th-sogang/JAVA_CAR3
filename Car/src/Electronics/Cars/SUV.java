package Electronics.Cars;

public class SUV extends AbstractCar {
    public SUV (String brand) {
        super(brand);
    }


    //추상 메소드 accelerate()를 반드시 오버라이딩해야 한다
    @Override
    public void accelerate(){
        this.speed += 5;
        System.out.println(this.brand + " 가속 중! 현재 속도: " + this.speed + "km/h");
    }
}