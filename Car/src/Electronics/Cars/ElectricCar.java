package Electronics.Cars;

public class ElectricCar extends Car{
    private int batteryLevel;

    public ElectricCar(String brand,int speed, int batteryLevel){
        super(brand, speed);
        this.batteryLevel=batteryLevel;

    }

    public ElectricCar(String brand){
        super(brand);
        this.batteryLevel=100;
    }

    public void showInfo(){
        System.out.println("브랜드: "+ getBrand()+" 속도: "+getSpeed()+" 배터리 잔량: "+batteryLevel+"%");
    }

    @Override
    public void accelerate() {
        if (batteryLevel >= 20) {
            super.accelerate();
            batteryLevel -= 5;
            System.out.println("배터리 잔량: " + batteryLevel + "%");
        } else {
            System.out.println(getBrand()+ ":배터리가 부족하여 가속할 수 없습니다.");
        }
    }
}
