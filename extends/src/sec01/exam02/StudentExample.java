package sec01.exam02;

public class StudentExample {
    static void main(String[] args) {
        Student student = new Student ("홍길동", "123456-1234567",1);
        System.out.println("student.name = " + student.name);
        System.out.println("student.ssn = " + student.ssn);
        System.out.println("student.studentNo = " + student.studentNo);
    }
}
/*
메서드 재정의(Method Overriding)
부모 클래스의 메서드가 자식클래스에서 사용될 때 자식 클래스에 맞게 수정이 필요할 경우 메서드를 오버라이딩(덮어쓰기)할 수 있습니다.
-부모 메서드와 동일한 시그니처를 가져야 합니다.
-접근 제한자를 더 좁은 범위로 재정의할 수 없습니다.
-새로운 예외를 추가하여 throws 할 수 없습니다.

메서드가 재정의될 경우 부모 객체 메서드가 숨겨지며, 자식 객체에서 메서드를 호출하면 재정의된 자식 메서드가 호출됩니다.
                                class ChildExample {
class Parent {                      public static void main(String[] args) {
    void method1()  { ... }             Child child = new Child();
    void method2()  { ... }             child.method1(); //Parent의 메서드호출
}                                       child.method2(); //Child의 메서드호출(재정의된 메서드가 우선순위가 높습니다.)
class Child extends Parent {            child.method2(); //Child의 메서드호출
    void method2()  { ... }
    void method3()  { ... }
}
 */