package sec01.exam04.package1;
//필드와 메서드의 접근 제한 예제입니다.
public class A {
    //필드
    public int field1;
    int field2;
    private int field3;
    //생성자
    public A(){
        //클래스 내부에서는 접근제한자에 관계없이 필드, 메서드들 모두 사용이 가능합니다.
        field1 = 1;
        field2 = 1;
        field3 = 1;

        method1();
        method2();
        method3();
    }
    //메서드
    public void method1() {}
    void method2() {}
    private void method3() {}
}
/*
필드와 메서드의 접근 제한
//필드선언
[ public | protected | private ] [ static ] 타입 필드;
//메서드선언
[ public | protected | private ] [ static ] 리턴 타입 메서드(...) {...}
 */