package sec03.exam01;

public class CarExample {
    static void main(String[] args) {
        //Car 객체를 생성함과 동시에 color와 cc를 초기화해줍니다.
        Car myCar = new Car("검정",3000);
        //Car myCar = new Car(); 기본 생성자가 없기 때문에 사용할 수 없습니다.
        //생성자가 없으면 기본 생성자를 자동으로 만들어 줍니다. (최소 하나의 클래스 생성자를 갖습니다.)
        System.out.println(myCar.color);
        System.out.println(myCar.cc);

    }
}
