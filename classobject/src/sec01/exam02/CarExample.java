package sec01.exam02;

public class CarExample {
    static void main(String[] args) {
        //객체 생성
        Car myCar = new Car();

        //필드 값 출력
        System.out.println("제조회사: " + myCar.company);
        System.out.println("모델명: " + myCar.model);
        System.out.println("색상: " + myCar.color);
        System.out.println("최고속도: " + myCar.maxSpeed);
        System.out.println("현재속도: " + myCar.speed);

        //필드 값을 변경
        myCar.speed = 60;
        System.out.println("수정된 속도: " + myCar.speed);
    }
}
