package sec01.exam01;


public class StringEqualsExample {
    static void main(String[] args) {

/*
참조 타입
기본 타입의 변수들이었는데 참조 타입과의 다른 점을 알아봅시다.
참조 타입의 종류와 참조변수의 역할을 정확히 이해하는 것을 목표로 합니다.
- 기본 타입(primitive type):
  정수, 실수, 문자, 논리 리터럴을 변수에 직접 값으로 저장합니다
  크기가 명확
- 참조 타입(reference type):
  객체(object)의 번지를 참조하는 타입입니다.

  배열, 열거, 클래스, 인터페이스

  데이터 타입
  기본타입                          |                참조타입
  정수타입                                             배열 타입
    byte, char, short, int, long                     열거 타입
  실수타입                                             클래스
    float, double                                   인터페이스
  논리타입
    boolean

 기본 타입 변수와 참조 타입 변수의 차이점
 int age = 25;
 double price = 100.5;

 String name="홍길동";
 String hobby="독서";

 스택 메모리영역                                   힙 메모리영역
 참조타입변수     name    100               주소값100번지 String 객체저장 홍길등
               hobby    200                   200번지 String 객체저장 독서

 기본타입변수     price   100.5

 참조타입의 변수들은 힙 메모리영역 안의 주소를 참조(찾아가게)된다.

 메모리 사용 영역(JVM이 돌아가면서 갖게 되는 영역)(Runtime Data Area)
 메서드 영역 (Method Area)
 -클래스별로 정적 필드(static field), 상수(constant), 생성자(constructor), 메서드(method)코드 등을 분류해 저장합니다.
 1. 힙영역(Heap Area)
 -  객체와 배열이 생성되는 영역
 2. JVM 스택 영역
 -  메서드가 호출되면 프레임(스택)이 추가되고, 메서드 종료되면 프레임이 제거됨.
    - 프레임 내부의 기본타입변수 스택에 대한 이해
    char v1 = 'A';          1 v1-A
    if (v1 == 'A'){         2 v3-3.14
        int v2 = 100;         v2-100
        double v3 = 3.14;     v1-A      {과 동시에 변수(v2, v3)가 쌓이고 }과 동시에 없어짐
    }
    boolean v4 = true;      3 v4-true   v4가 다시 쌓임
                              v1-A
    참조 타입 변수는 스택영역에 힙 영역에 생성된 객체의 주소를 가집니다.
    int[] scores = {10, 20, 30} 객체가 힙 영역에 저장이 되고,
         scores는 배열에 대한 참조변수가 되는데 객체에 대한 주소값을 담게 됩니다.
         스택 영역                  힙 영역
         scores-5번지              5번지 - 10, 20, 30

 메모리 영역(Runtime Data Area)
 -메서드 영역(Method Area)               클래스를 로드한 메모리를 가지고 있는 것
 클래스-1          ...         클래스-n
 정적 필드/상수                 정적 필드/상수
 메서드 코드                    메서드 코드
 생성자 코드                    생성자 코드

 -힙 영역(Heap Area)                     객체들이 만들어지는 영역
 객체-1 배열-2 객체-3 배열-4 객체-5
 객체-6 배열-7 객체-8 배영-9 ...객체-n

 -JVM 스택(Stack)                       메서드 호출됨과 동시에 쌓이는 부분 (먼저 들어간 것이 나중에 나오는 스택을 이용)
 프레임-n <-push ->pop
    변수-n
    변수-1
 .
 .
 .
 프레임-1 <-push ->pop
    변수-n
    변수-1

        비교연산자
참조 변수의 ==, != 연산
참조 타입 변수 간의 ==, != 연산은 동일 객체를 참조하는지, 다른 객체를 참조하는지 알아볼 때 사용합니다.
참조 타입 변수 간의 ==, != 연산자는 메모리 주소 번지 값의 비교를 합니다.
(값의 비교가 아닌동일 메모리를 사용하는 객체인지를 비교)

같으면 true를 다르면 false를 반환합니다.
같으면 false를 다르면 true를 반환합니다.

스택영역            힙영역                         refVar1 == refVar2 //false
refVar1         -> 객체1                         refVar2 == refVar3 //true
refVar2         -> 객체2                         refVar2 != refVar3 //false
refVar3         -> 객체2(위와 동일한 주소값)        refVar1 != refVar3 //true

null과 NullPointerException
null
참조 타입 변수는 객체를 참조하지 않는다는 뜻으로 아무 값도 없다는 의미의 null 값을 가질 수 있습니다.
null로 초기화된 참조 변수도 스택 영역에 생성됩니다.
(참조하고 있는 힙 영역의 개체가 없다.)

스택영역            힙영역
refVar1-주소값    -> 객체1                         refVar1 == null //false
refVar2-null                                     refVar1 != null //true
                                                 refVar2 == null //true
                                                 refVar2 != null //false

NullPointerException
예외(Exception)는 프로그램 실행 도중 발생하는 오류를 의미합니다.
NullPointerException은 참조 타입 변수가 null 상태에서 존재하지 않는 객체의 데이터나 메서드를
사용할 경우에 발생합니다. 해당 참조 변수가 객체를 참조하도록 수정하여 해결합니다.
    int[] intArray = null;
    intArray[0] = 10;   //NullPointerException

    String str = null;
    System.out.println("총 문자수: " + str.length()); //NullPointerException
String 타입
String 변수에 문자열 리터럴을 대입할 경우 String 객체로 생성되고 변수가 String 객체를 참조합니다.
    String name = "홍길동";
    String hobby = "자바";
    스택영역                    힙 영역에서 객체로서 관리
    name            ->          홍길동 String 객체
    hobby           ->          자바  String 객체

문자열 리터럴이 동일한 경우 같은 String 객체를 공유합니다.
    String name1 = "홍길동";
    String name2 = "홍길동";
    스택영역                    힙 영역
    name1           ->          홍길동 String 객체
    name2           ->

new 연산자는 객체 생성 연산자입니다.
힙 영역에 새로운 String 객체를 생성합니다. (값이 같은 다른 객체가 생성됩니다.)
    스택영역                    힙 영역
    name1           ->          홍길동 String 객체
    name2           ->          홍길동 String 객체(다른 주소값)

    String name1 = "홍길동";           name1 == name2  //true 문자열 리터럴을 공유하고 동일한 주소값을 가집니다.
    String name2 = "홍길동";           name2 == name3  //false
    String name3 = new String("홍길동");
                   String이라는 클래스는 문자열 리터럴값을 인자를 받아 공간을 새롭게 할당하고, 스트링 객체를 생성해줍니다.
String 타입의 문자열 값 자체를 비교할 때는 equals() 메소드를 활용해야 합니다.
== : 객체의 메모리 주소를 비교하기에 값 비교에는 적합하지 않습니다.
equals(): String 클래스의 메소드로 문자열 간의 값 비교를 할 때 사용합니다.
    boolean result = str1.equals(str2); //값이 같다면 true, 다르다면 false를 반환합니다.
                   원본문자열    비교 문자열

 */

        String strVar1 = "홍길동";
        String strVar2 = "홍길동";
        if (strVar1 == strVar2){
            System.out.println("strVar1과 strVar2의 참조가 같다.");
        }else if(strVar1.equals(strVar2)) {
            System.out.println("strVar1과 strVar2의 참조가 다르고, 문자열 리터럴 값이 같다.");
        }else{
            System.out.println("strVar1과 strVar2의 참조가 다르고, 문자열 리터럴 값이 다르다.");
        }

        String strVar3 = new String("홍길동");
        String strVar4 = new String("홍길동");
        if(strVar3.equals(strVar4)) {
            System.out.println("strVar1과 strVar2의 참조가 다르고, 문자열 리터럴 값이 같다.");
        }else{
            System.out.println("strVar1과 strVar2의 참조가 다르고, 문자열 리터럴 값이 다르다.");
        }

    }
}
/*
String 변수 초기값으로 null을 대입할 수 있습니다.
이때 null은 String 변수가 참조하는 객체가 없음을 의미합니다.
String hobby = null;
String hooby = "여행";
hobby = null;

참조를 잃은 String 객체는 쓰레기 수집기(Garbage Collector)를 통해 메모리에서 자동제거합니다.
스택영역                       힙 영역
hobby           ->         여행
↓                           ↓
hobby-null                  X 쓰레기 객체(메모리에서 자동제거)

 */

