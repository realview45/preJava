package sec01.exam01;

public class CellPhone {
    //필드
    String model;
    String color;
    //메서드
    void powerOn(){
        System.out.println("전원을 켭니다.");
    }
    void powerOff(){
        System.out.println("전원을 끕니다.");
    }
    void bell() {
        System.out.println("벨이 울립니다.");
    }
    void sendVoice(String message) {
        System.out.println("자기: " + message);
    }
    void receiveVoice(String message) {
        System.out.println("상대방: " + message);
    }
    void hangUp() {
        System.out.println("전화를 끊습니다.");
    }
}

/*
클래스 상속
객체 지향 프로그램에서 부모 클래스의 멤버를 자식 클래스에게 물려줄 수 있습니다.
이를 클래스 상속이라고 하며 이미 개발된 클래스를 재사용하여 새로운 클래스를 만들기에 중복되는 코드를 줄일 수 있습니다.
뿐만 아니라 부모 클래스의 한번의 수정으로 모든 자식 클래스까지 수정되는 효과가 있어 유지보수 시간이 줄어듭니다.
                                public class A {
부모클래스   method1()                   int field1;
(A.java)    field1                     void method1() { ... }
                                                A를 상속
            ↑                   public class B extends A {
자식클래스    field2                     String field2;
(B.java)   method2()                   void method2 { ... }
                                }
                                자식클래스에서 method1과 field1을 사용할 수 있습니다.

자식 클래스 선언 시 부모 클래스를 선택할 수 있습니다. 그 방법은 자식 클래스명 뒤에 extends를 붙이고
        그 뒤에는 부모 클래스를 기술하면 됩니다.
        클래스 간의 상속은 단 하나에 대해서만 받을 수 있습니다.
class 자식클래스 extends 부모클래스 {
    //필드
    //생성자
    //메서드
}
class SportsCar extends Car {
}
 */


