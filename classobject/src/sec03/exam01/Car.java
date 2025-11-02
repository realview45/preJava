package sec03.exam01;
//생성자 호출 예제
public class Car {
    // 필드
    String color;
    int cc;
    // 생성자                  parameter
    public Car(String color, int cc) {
        this.color = color;
        this.cc = cc;
    }
}
/*
생성자 선언
생성자 선언은 클래스 안에 다음과 같이 클래스 명으로된 생성자 블록을 작성합니다.
클래스 ( 매개변수선언, ... ){
    //객체의 초기화 코드        생성자 블록
}
매개 변수 선언은 색략할 수도 있고 여러 개 선언할 수도 있습니다.
클래스에 생성자가 명시적으로 선언되었을 경우 반드시 선언된 생성자를 호출하여 객체를 생성합니다.

오버로딩(overloading)
메서드 아이덴티티(methood identity)란 객체 내에서 메서드를 구별하는 식별자입니다.
네서드 아이덴티티는 메서드 이름, 매개변수 타입, 반환 타입 등의 정보를 포함합니다.

같은 이름의 메서드라도 매개변수 타입이나 반환 타입이 다르다면 다른 메서드 아이덴티티를 가집니다.
이를 메서드 오버로딩(overloading)이라고 합니다.
//같은이름의 다른 기능을 하는 것 생성자도 가능

자바(Java)에서는 메서드 아이덴티티를 구별하기 위해 메서드 시그니처(method signature)를 사용합니다.
메서드 시그니처는 메서드 이름과 매개변수 타입을 결합한 것입니다.

필드 초기화
매개변수이름은 필드이름과 유사하거나 동일한 것을 사용을 권장합니다.
필드와 매개변수의 이름이 완전히 동일할 경우 this 필드로 표현합니다.
public Korean(String name, String ssn) {
    this.name = name;
        필드    매개변수
    this.ssn = ssn;
        필드    매개변수
}
생성자 오버로딩(overloading)
외부에서 제공되는 다양한 데이터를 사용하여 객체화하기 위해 매개 변수를 달리하는 생성자 여러개를 선언할 수 있습니다.
이를 생성자 오버로딩이라고 합니다.
public class 클래스 {
    클래스 ( [타입 매개변수, ...] ) {
    ...             //매개 변수의 타입, 개수, 순서가 다르게 선언
    }
    클래스 ( [타입 매개변수, ...] ) {
    ...
    }
}
public class Car {
    Car() { ... }
    Car(String model) { ... }
    Car(String model, String color) { ... }
    Car(String model, String color, int maxSpeed) { ... }
}
 */