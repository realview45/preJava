package sec04.exam03;

public class CarExample {
    static void main(String[] args) {
        Car myCar = new Car();
        myCar.setGas(5);
        boolean gasState = myCar.isLeftGas();//가스가 있습니다.
        if(gasState) {
            System.out.println("출발합니다.");
            myCar.run();//54321 없습니다.
        }
        if (myCar.isLeftGas()) {
            System.out.println("gas를 주입할 필요가 없습니다.");
        }else {
            System.out.println("gas를 주입해주세요.");
        }
    }
}
