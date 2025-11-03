package sec01.exam04;
//메서드 오버라이딩 중 부모클래스 메서드을 활용하는 예제입니다.
public class Airplane {
    public void land() {
        System.out.println("착륙합니다.");
    }
    public void fly(){
        System.out.println("일반 비행을 합니다.");
    }
    public void takeOff() {
        System.out.println("이륙합니다.");
    }
}
