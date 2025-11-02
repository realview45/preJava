package sec05.exam01;
//정적 멤버에 대한 예제입니다.
public class Calculator {

    static double pi = 3.141592;
    static int plus(int x, int y){
        return x + y;
    }
    static int minus(int x, int y){
        return x - y;
    }
        /*
클래스 인스턴스 멤버와 정적 멤버
클래스에 선언된 필드와 메서드가 모두 객체 내부에 포함되는 것은 아닙니다.
객체가 있어야 사용가능한 멤버가 있고, 그렇지 않은 멤버도 있습니다.
객체가 생성돼야 사용가능한 멤버를 인스턴스(Instance)멤버라고 합니다.
클래스명에 도트 연산자를 활용하여 사용가능한 멤버를 정적(static) 멤버라고 합니다.
                       (필드, 메서드)
클래스 인스턴스 멤버와 정적 멤버
인스턴스(instance) 멤버는 객체마다 가지고 있는 멤버입니다.
-인스턴스 필드: 힙영역의 객체마다 가지고 있는 멤버로 객체마다 다른 데이터를 저장합니다.
-인스턴스 메서드: 객체가 있어야 호출가능한 메서드로 클래스코드(메서드 영역)에 위치하지만,
    이해하기 쉽도록 객체마다 가지고 있는 메서드라고 생각해도 됩니다.
정적(static) 멤버는 객체와 상관없는 멤버로 클래스 코드(메서드 영역)에 위치합니다.
-정적 필드 및 상수: 객체 없이 클래스만으로도 사용가능한 필드입니다.
-정적 메서드: 객체가 없이 클래스만으로도 호출가능한 메서드입니다.

인스턴스 멤버와 this
인스턴스(instance)멤버: 객체를 생성한 후 사용할 수 있는 필드와 메서드
public class Car {                                          힙 영역
    //필드                                스택 영역           Car 객체      메서드 영역(객체 생성뒤 사용가능)
    int gas;                            myCar       ->      gas:10      void setSpeed(int speed) {...}
    //메서드                             yourCar     ->      Car 객체
    void setSpeed(int speed) {...}                          gas:20
}
Car myCar = new Car();
myCar.gas = 10;
myCar.setSpeed(60);

Car yourCar = new Car();
yourCar.gas = 20;
yourCar.setSpeed(80);

this는 객체 내에서 인스턴스 멤버에 접근하기 위해 사용합니다.
생성자와 메서드의 매개변수 이름이 필드와 동일할 경우, 필드임을 지정하기 위해 주로 사용합니다.
Car(String model) {
    this.model = model;
}
void setModel(String model) {
    this.model = model;
}
정적 멤버와 static
정적(static) 멤버: 클래스에 고정된 멤버로서 객체를 생성하지 않고 사용할 수 있는 필드와 메서드입니다.
정적멤버의 선언은 다음과 같이 작성합니다.
public class 클래스 {
    //정적 필드
    static 타입 필드 [= 초기값];
    //정적 메서드
    static 리턴 타입 메서드(매개변수선언, ...) {...}
}
정적 필드와 정적 메서드는 클래스의 고정된 멤버이므로 클래스 로더가 클래스(바이트코드)를 로딩해서
    메서드 메모리 영역에 적재할 때 클래스별로 관리됩니다. 따라서 클래스 로딩이 끝나면 바로 사용가능합니다.
            바이트 코딩
            바이트 코드 로딩   세팅
 클래스 로더      ->         메서드 영역
    ↑바이트 코드 읽기       1.정적 필드
  클래스(.class)          2.정적 메서드

정적 멤버 사용은 클래스 이름과 함께 도트 연산자로 접근합니다.
클래스.필드;
클래스.메서드(매개값, ...);
public class Calculator {
    static double pi = 3.14159;
    static int plus(int x, int y) {...}
    static int minus(int x, int y) {...}
}
double result1 = 10 * 10 * Calculator.pi;
int result2 = Calculator.plus(10, 5);
int result3 = Calculator.minus(10, 5);

인스턴스 멤버 vs 정적 멤버
인스턴스 멤버와 정적 멤버 선택 기준
-객체마다 다를 수 있는 필드값 -> 인스턴스 필드로 선언
-그렇지 않고 객체마다 다를 필요가 없는 필드값 -> 정적 필드로 선언
public class Calculator {
    String color;               //계산기별로 색깔이 다를 수 있습니다.
    static double pi = 3.14159; //계산기에서 사용하는 파이 값은 동일합니다.
}
-메서드 블록에 인스턴스 필드 또는 인스턴스 메서드를 사용할 경우->인스턴스메서드로 선언
-그렇지 않을 경우 -> 정적 메서드로 선언
public class Calculator {
    String color;                                       //인스턴스 필드
    void setColor(String color) { this.color = color; } //인스턴스 메서드
    static int plus(int x, int y) { return x + y; }     //정적 메서드
    static int minus(int x, int y) { return x - y; }    //정적 메서드
}
 */
/*
    정적 메서드 선언 시 주의할 점
    정적 메서드 선언 시 그 내부에 인스턴스 필드 및 인스턴스 메서드 사용이 불가능합니다.
    또한 그 객체 자신을 참조하는 this 키워드도 사용이 불가능합니다.
    public class ClassName {
        //인스턴스 필드와 메서드
        int field1;
        void method1() {...}
        //정적 필드와 메서드
        static int field2;
        static void method2() {...}
        //정적 메서드
        static void Method3 {
            //this.field1 = 10;
            //this.method1(); 컴파일 에러
            field2 = 10;
            method2();
        }
    }
    정적 메서드에서 인스턴스 멤버를 사용하려는 경우
    객체 우선 생성 후 참조 변수로 접근
    static void Method3() {
        ClassName obj = new ClassName();
        obj.field1 = 10;
        obj.method1();
    }
    main() 메서드도 정적 메서드이므로 동일 규칙이 적용됩나다.
    public class Car{
        int speed;
        void run() {...}
        public static void main(String[] args) {
            //speed = 60;
            //run(); 컴파일 에러
        }
    }
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.speed = 60;
        myCar.run();
    }
    싱글톤(singleton)
    전체 프로그램에서 단 하나의 객체만 만들도록 보장하는 코딩 기법입니다.
    싱글톤 작성 방법
    1. 클래스 외부에서 new 연산자를 통해 생성자를 호출하는 것이 불가하도록 private 접근제한자를 사용합니다.
    2. 자신의 타입인 정적 필드 선언 후 자신의 객체를 생성해 초기화합니다.
    3. 외부에서 호출할 수 있는 getInstance()를 선언합니다. 하나 만들어진 객체를 가져다 이용합니다.
    4. 정적 필드에서 참조하는 자신의 객체를 리턴합니다.
    public class 클래스 {
        //정적 필드
        private static 클래스 singleton = new 클래스 ();
        //생성자
        private 클래스() {} //외부에서 이 클래스에 대해 new를 할 수 없게 됩니다.
        //정적 메서드
        static 클래스 getInstance() { //즉, getInstance()이외에 객체를 만들 방법이 없습니다.
            return singleton;
        }
    }
    클래스 변수1 = 클래스.getInstance();
    클래스 변수2 = 클래스.getInstance();
    스택 영역                       힙 영역
    변수1             ->          싱글톤 객체
    변수2
 */
}
