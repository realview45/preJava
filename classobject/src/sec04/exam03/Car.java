package sec04.exam03;

public class Car {
    //필드
    int gas;
    //메서드
    void setGas(int gas) {
        this.gas =gas;
        return;//gas필드를 불러와 저장해줍니다.
    }
    boolean isLeftGas() {
        if(gas == 0) {//가스가 있는지 없는지 반환해줍니다.
            System.out.println("gas가 없습니다.");
            return false;
        }
        System.out.println("gas가 있습니다.");
        return true;
    }
    void run() {//가스가 없어질 때까지 달립니다.
        while(true){
            if(gas>0){
                System.out.println("달립니다. (gas 잔량: " + gas + ")");
                gas -=1;
            }else{
                System.out.println("멈춥니다. (gas 잔량: " + gas + ")");
                return;
            }
        }
    }
}
