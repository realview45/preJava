package sec03.exam02;

public class CarExample {
    public static void main(String[] args) {
        //생성자의 오버로딩 예제입니다.
        Car car1 = new Car(); //기본 생성자
        System.out.println("car1.company = " + car1.company);
        System.out.println();

        Car car2 = new Car("자가용"); //model 필드 초기화
        System.out.println("car2.company = " + car2.company);
        System.out.println("car2.model = " + car2.model);
        System.out.println();

        Car car3 = new Car("자가용", "빨강"); //model과 color 필드 초기화
        System.out.println("car3.company = " + car3.company);
        System.out.println("car3.model = " + car3.model);
        System.out.println("car3.color = " + car3.color);
        System.out.println();

        Car car4 = new Car("택시","검정",200); //model과 color 그리고 maxSpeed필드를 초기화
        System.out.println("car4.company = " + car4.company);
        System.out.println("car4.model = " + car4.model);
        System.out.println("car4.color = " + car4.color);
        System.out.println("car4.maxSpeed = " + car4.maxSpeed);
        //parameter를 달리해줘서 다양한 생성자들을 만들어 주게 됐고,
        // 생성자들은 new라는 연산와 동시에 필요에 따라 찾아가게끔 동작하게 만들었습니다.
    }
}
/*
매개변수의 타입, 개수, 선언된 순서 같은 경우, 매개 변수 이름만 바꾸는 것은 생성자 오버로딩인 아닙니다.
Car(String model, String color) {...}
Car(String color, String model) {...}//오버로딩이 아님

다른 생성자 호출: this()
생성자에서 다른 생성자 호출하는 방법입니다.
클래스( [매개변수,...]){
    this( 매개변수, ..., 값, ...); 클래스의 다른 생성자 호출
    실행문;
}
이렇게 하면 필드 초기화 내용을 한 생성자에만 집중 작성하고 나머지 생성자는 초기화 내용을 가진 생성자로 호출할 수 있습니다.
이 방법의 이점은 생성자 오버로딩 증가 시 중복 코드 발생 문제를 해결할 수 있습니다.
this()는 생성자 첫 줄에서만 허용됩니다.
 */
