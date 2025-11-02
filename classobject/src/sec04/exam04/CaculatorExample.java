package sec04.exam04;
public class CaculatorExample {
    static void main(String[] args) {
        Calculator myCalc = new Calculator();
        myCalc.execute();
    }
}
/*
객체 외부에서 메서드 호출
우선 클래스로부터 생성된 객체가 있어야 합니다.
클래스 참조변수 = new 클래스(매개값, ...);
참조 변수와 도트 연산자를 사용하여 메서드를 호출합니다.
참조변수.메서드(매개값, ...); //리턴값이 없거나, 있어도 리턴값을 받지 않을 경우
타입변수 = 참조변수.메서드(매개값, ...); //리턴값이 있고, 리턴값을 받고 싶을 경우

Car myCar = new Car();
myCar.keyTurnOn();
myCar.run();
int speed = myCar.getSpeed();
 */