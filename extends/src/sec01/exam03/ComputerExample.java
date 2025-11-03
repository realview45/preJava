package sec01.exam03;

public class ComputerExample {
    static void main(String[] args) {
        int r = 10;
        Calculator calculator = new Calculator();
        System.out.println("원의 면적: " + calculator.areaCircle(r));

        Computer computer = new Computer();
        System.out.println("원의 면적: " + computer.areaCircle(r));
                                        //cal의 메서드가 오버라이딩되어 다른 값을 출력합니다.
    }
}
/*
메서드 재정의(Method Overriding)
자식 클래스 내부에서 재정의된 부모 클래스 메서드를 호출해야하는 경우에는 명시적으로 super 키워드를 붙여
            부모 메서드를 호출할 수 있습니다.
super.부모메서드();
class Parent {
    void method1() { ... }
    void method2() { ... }
}                                        <- 상속    class Child extends Parent {
                                                        void method2() { ... }
                                                        void method3() {
                                                            method2();      재정의된 호출
                                                            super.method2();부모메서드호출
                                                        }
                                                    }





 */