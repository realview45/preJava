package sec01.exam05;

public class Car {
    //필드
    private  int speed;
    private boolean stop;
    //메서드
    public int getSpeed() {
        return this.speed;
    }
    public void setSpeed(int speed) {
        if (speed < 0) {
            //필드와 매개변수의 이름이 완전히 동일할 경우 this 필드로 표현합니다.
            this.speed = 0;
            return;
        } else {
            this.speed = speed;
        }
    }
    //boolean 타입의 Getter Setter 생성코드입니다.
    public boolean isStop() {
        return stop;
    }

    public void setStop(boolean stop) {
        this.stop = stop;
        speed = 0;
    }
}
