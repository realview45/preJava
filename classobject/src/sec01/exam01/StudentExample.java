package sec01.exam01;
//main()메서드를 갖고있는 실행용 클래스입니다.
public class StudentExample {
    static void main(String[] args) {
        Student s1 = new Student();
        System.out.println("s1변수가 Student 객체를 참조합니다.");

        Student s2 = new Student();
        System.out.println("s2변수가 또 다른 Student 객체를 참조합니다.");
    }
}
/*
객체 지향 프로그래밍
객체(Object) 물리적으로 존재하거나 추상적으로 생각할 수 있는 것 중에서 자신의 속성을 가지며 식별 가능한 것을 말합니다.
객체는 속성(필드(field) + 동작(메서드(method))로 구성되어 있습니다.

현실 세계                                  자바
사람                       ->            사람 객체
[속성]이름, 나이          소프트웨어         이름, 나이(필드)
[동작]웃다, 먹다          객체모델링         먹다, 웃다(메서드)

자동차                                    자동차 객체
[속성]색깔, 속도             ->            색깔, 속도(필드)
[동작]달린다, 멈춘다                        달린다, 멈춘다(메서드)

객체와 클래ㅐ스
클래스(class)는 객체의 설계도입니다. 붕어빵기계
인스턴스(instance)는 클래스로부터 만들어진 객체를 의미합니다. 붕어빵
객체지향 프로그래밍 단계
- 클래스 설계 -> 설계된 클래스로 사용할 객체 생성 -> 객체 이용
                    new라는 연산자 이용
객체를 생성하는 순서
개발자 -> 클래스(설계도) -> 인스턴스(객체)
     설계          인스턴스화    메모리에 만듭니다.

객체와 클래스
객체 구상 후 클래스 이름을 결정합니다. 클래스명은 식별자 작성 규칙에 따라야 합니다.
- 하나 이상의 문자로 이루어질 것
- 첫 글자에는 숫자가 올 수 없음
- $, _외의 특수 문자는 사용할 수 없음
- 자바 키워드는 사용할 수 없음
Calculator, Car, Member, CharClient, CharServer, Web_Browser
클래스 이름.java로 소스 파일 생성
public class 클래스이름 {

}

객체 생성과 클래스 변수
클래스로부터 객체를 생성합니다.
-new 클래스();
-new 연산자로 메모리 힙 영역에 객체를 생성합니다.
클래스 변수;
변수 = new 클래스();

클래스 변수 = new 클래스();
                new연산이 끝나면 메모리 주소가 옵니다.
객체 생성 후 객체 메모리 주소가 리턴됩니다.
클래스 변수에 저장하여 변수 통해 객체 사용이 가능합니다.
reference variable은 address를 가집니다.
            이 address를 통해 힙 영역에서 객체를 찾습니다.

public class Student {
}
public class StudentExample {
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println("s1 변수가 Student 객체를 참조합니다.")

        //타입이 Student class의 참조변수일 뿐입니다.
        Student s2 = new Student();
        System.out.println("s2 변수가 또 다른 Student 객체를 참조합니다.");
    }
}
스택 영역                   힙 영역
s1           참조->      Student 객체
s2           참조->      Student 객체

클래스의 두 용도
라이브러리(API: Application Program Interface) 클래스로 활용되며 이때는
    객체 생성 및 메서드 제공 역할을 합니다.
실행 클래스는 main() 메서드 제공 역할을 합니다.
 */
//객체를 만들기 위한 라이브러리용 클래스로 사용(붕어빵 기계)
/*
    클래스 멤버                              public class ClassName {
    -필드(Field) 객체의 데이터가 저장되는 곳           int fieldName;
    -생성자(Constructor) 객체 생성 시 초기화 역할 담당 ClassName() { ... }
    -메서드(Method) 객체의 동작에 해당하는 실행 블록    void methodName() { ... }
                                            }
    필드(Field)
    필드는 객체의 고유 데이터, 부품 객체, 상태 정보를 저장합니다.
    필드를 선언하고 생성한 뒤 이를 읽고 변경하는 방법을 학습해보겠습니다.
    객체의 고유 데이터를 의미하며 객체가 가져야 할 부품, 객체의 현재 상태 데이터 등을 저장합니다.
    자동차 객체                  자동차 클래스
    [고유 데이터]                public class Car {
    제작회사                        String company;
    모델                           String model;
    색깔                           String color;
    최고 속도                       int maxSpeed;
    [상태 데이터]
    현재 속도                       int speed;
    엔진 회전 수                     int rpm;
    [부품]
    차체                            Body body;
    엔진                            Engine engine;
    타이어                          Tire tire;
                                }
    필드 선언
    클래스 중괄호 블록 어디서든 존재 가능합니다. 생성자와 메서드 중괄호 블록 내부에는 선언 불가합니다.
    변수와 선언 형태가 유사하나 변수가 아님에 주의해야 합니다.
    타입 필드 [ = 초기값];
            [넣어도되고 안넣어도 됩니다]
    class XXX {
        String company = "현대자동차";
        String model = "그랜저";
        int maxSpeed = 300;
        int productionYear;
        int currentSpeed;
        boolean engineStart;
    }
    초기값은 주어질 수도, 생략할 수도 있습니다.
    0, false, null값을 줍니다.
    필드값 읽고 변경하는 작업을 말합니다.
    클래스 내부 생성자 및 메소드에서 사용하는 경우 필드 이름으로 읽고 변경합니다.
    클래스 외부에서 사용하는 경우 클래스로부터 객체를 생성한 뒤 필드를 사용합니다.
    Person 클래스                      Car 클래스
    void method() {                   //필드
        //Car 객체 생성                 int speed;
        Car myCar=new Car();
        //필드 사용                     //생성자
        myCar.speed=60;                Car() {
    }                                       Speed=0;
                                       }
                                       //메서드
                                       void method(...){
                                            Speed=10;
                                       }
 */