package sec04.exam01;

public class CalculatorExample {
    static void main(String[] args) {
        Calculator myCalc = new Calculator();
        myCalc.powerOn();

        int result = myCalc.plus(5, 6);
        System.out.println("result = " + result);

        byte x = 10;
        byte y = 4;
        double result2 = myCalc.divide(x, y);//byte값이 int값으로 자동 형변환됩니다.
        System.out.println("result2 = " + result2);

        myCalc.powerOff();
    }
}
/*
클래스의 메서드
메서드는 같은 클래스로부터 만들어진 객체가 공동으로 가질 수 있는 함수입니다.
메서드 선언부(signature)
리턴 타입 : 메서드가 리턴하는 결과의 타입을 표시합니다.
메서드 이름 : 메서드의 기능이 드러나도록 식별자 규칙에 맞게 명명합니다.
매개 변수 선언 : 메서드 실행할 때 필요한 데이터를 받기 위한 변수를 선언합니다.
메서드 실행 블록 : 실행할 코드를 작성합니다.

메서드가 리턴하는           메서드가 실행할 때
결과 타입 표시            필요한 데이터를 받기 위한 변수
↓                       ↓
리턴타입 메서드 이름([매개변수선언, ...]) {
        실행할 코드를 작성하는 곳
        .                   메서드 실행 블록
        .
}
메서드 리턴 타입
리턴 타입은 메서드를 실행한 후의 결과값의 타입을 말합니다.(없을 수도 있다void).
리턴값이 있는 경우 리턴 타입을 선언부에 명시해야 합니다.
void powerOn() {...}
double divide(int x, int y) {...}
리턴값 존재 여부에 따라 메서드 호출방법이 다릅니다.
powerOn();
double result = divide(10,20);

int result = divide(10,20);//컴파일 에러

전원 버튼                                               나누기 버튼
powerOn()메서드                <-      계산기     ->      divide()메서드
전원을 켜고 끄는 기능 실행                                 나누는 기능
리턴값 없음                                              리턴값은 나눗셈 결과
리턴 타입으로 void 지정                                   리턴 타입으로 double 지정

 */

/*
메서드 명명 규칙
메서드 이름은 숫자로 시작하면 안됩니다. $와 _제외한 특수문자 사용이 불가합니다.
메서드 이름은 관례적으로 소문자로 시작하는 카멜 케이스로 작성합니다.
이는 서로 다른 단어가 혼합된 이름일 경우 뒤이어 오는 단어의 첫 글자를 대문자로 작성하는 방식입니다.
void run() {...}
void startEngine() {...}
String getName() {...}
int[] getScores() {...}

메서드의 매개변수를 선언하는 부분
매개 변수는 메서드 실행에 필요한 데이터를 외부에서 받아 저장할 목적으로 사용합니다.
double divide(int x, int y) {...}
double result = divide(10, 20);
byte b1 = 10;
byte b2 = 20;
double result = divide(b1,b2);
자못된 매개값을 사용하여 컴파일 에러가 발생하는 경우입니다.
double result = divide(10.5, 20.0);

매개 변수의 개수를 모를 경우 매개 변수를 배열 타입으로 선언해서 활용하면 좋습니다.
int sum1(int[] values) {}
int[] values = {1,2,3};
int result = sum1(values);
int result = sum1(new int[] {1,2,3,4,5});
 */