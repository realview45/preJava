package sec01.exam03;

public class FieldInitValueExample {
    static void main(String[] args) {
        FieldInitValue fiv = new FieldInitValue();
        //여러 필드타입들의 초기값
        System.out.println("fiv.byteField = " + fiv.byteField);
        System.out.println("fiv.shortField = " + fiv.shortField);
        System.out.println("fiv.intField = " + fiv.intField);
        System.out.println("fiv.longFeild = " + fiv.longField);

        System.out.println("fiv.booleanField = " + fiv.booleanField);
        System.out.println("fiv = " + fiv.charField);

        System.out.println("fiv = " + fiv.floatField);
        System.out.println("fiv = " + fiv.doubleField);

        System.out.println("fiv = " + fiv.arrField);
        System.out.println("fiv.referenceField = " + fiv.referenceField);
    }
}
/*
클래스 생성자(Constructor)
생성자는 new 연산자로 호출되는 중괄호{} 블록입니다.
new 연산자로 객체 생성 시 객체의 초기화를 담당합니다.

객체 초기화란 필드를 초기화하거나 메서드를 호출해서 객체를 사용할 준비를 하는 것을 말합니다.

생성자가 성공적으로 실행되면 힙 영역에 객체가 생성되고 객체 번지가 리턴됩니다.
스택 영역                   힙 영역
변수 100          ->       100번지의 객체
    객체의 번지    참조

기본 생성자(default constructor
클래스 내부에 생성자 선언을 생략할 경우 바이트 코드를 생성할 때 자동으로 추가됩니다.
[public] 클래스() {}
클래스에 생성자를 선언하지 않아도 new 생성자()로 객체 생성이 가능합니다.
Car myCar = new Car();                                  소스 파일(Car.java)
                기본 생성자                      public class Car {



                                                }

                                                        바이트 코드 파일(Car.class)
                                               public class Car {
                                                     public Car () { } //자동으로 추가
                                                            기본 생성자
                                                }
 */



