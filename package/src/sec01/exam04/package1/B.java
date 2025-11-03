package sec01.exam04.package1;

public class B {
    public B() {
        A a = new A();
        a.field1 = 1;   //public필드
        a.field2 = 2;   //default필드
        //a.field3 = 3;   //private필드(클래스 내부에서만 사용가능)

        a.method1();    //public메서드
        a.method2();    //default메서드
        //a.method3();    //private메서드
    }
}
