package sec04.exam04;
//객체 내부에서 메서드 호출(Call)
public class Calculator {
    //메서드
    int plus(int x, int y) {
        return x + y;
    }
    double avg(int x, int y) {
        double sum = plus(x, y);
        double result = sum / 2 ;
        return result;
    }
    void execute() {
        double result = avg(7, 10); //7과 10값이 위avg메서드를 호출해서 result로 반환되고
        println("실행결과: " + result); //str 값이 밑의println메서드를 호출해서 출력됩니다.
    }
    void println(String message) {
        System.out.println(message);
    }
}

/*
메서드 호출(Call)
메서드 호출은 클래스 내외부의 호출에 의해 메서드를 실행합니다.
내부의 경우 단순히 메서드 이름으로 호출합니다.
외부의 경우 클래스로부터 객체를 생성한 뒤 참조 변수를 사용하여 메서드를 호출해야 합니다.
외부                                  객체 내부
void 외부메서드() {              [메서드 선언]
    Car car = new Car();        void run() {}
    car.run();                  void stop() {}       <-
    car.stop();         ->      void sound() {}
    car.sound();       호출
}                               void 내부메서드() {
                                    run();
                                    stop();            ↑호출
                                    sound();
                                }
객체 내부에서 메서드 호출(Call)
메서드가 리턴값이 없거나(void) 있어도 받고 싶지 않은 경우
메서드(매개값, ...);
public class ClassName {
    void method1(String p1, int p2) { <-
                      홍길동     100
        2실행
    }   ↓
}
void method2() {
    method1("홍길동", 100);        ↑  1호출

}

 */

/*
메서드 오버로딩(overloading)
자바는 메서드 오버로딩을 지원해서 같은 이름의 메서드를 여러 개 선언할 수 있습니다.
메서드 오버로딩을 사용하면 같은 이름의 메서드에 매개값을 다양하게 받아 처리할 수 있도록 할 수 있습니다.
단 메서드 오버로딩을 하려면 매개 변수의 타입, 개수, 순서 중 하나가 달라야 합니다.
class 클래스 {
    리턴 타입   메서드이름   (타입 변수, ...) {...}

    동일       동일         매개변수의 타입, 개수, 순서가 달라야 함

    리턴 타입   메서드이름   (타입 변수, ...) {...}
int plus(int x, int y) {
    int result = x + y;
    return result;
}           //타입이 다릅니다.
double plus(double x, double y) {
    double result = x + y;
    return result;
}
메서드 오버로딩(overloading)
오버로딩된 메서드를 호출하는 경우 JVM은 매개값 타입을 보고 메서드를 선택합니다.
plus(10, 20);
plus(int x, int y)가 실행

plus(10.5, 20.3);
plus(double x, double y)가 실행

다음과 같이 int와 double을 혼용해서 인수를 전달하면 매개변수로 자동형변환 가능한 메서드를 호출합니다.
int x = 10;
double y = 20.3;
plus(x, y);
plus(double x, double y)가 실행
 */