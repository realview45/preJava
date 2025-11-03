package sec01.exam03.package1;
//생성자의 접근 제한 예제입니다.
public class A {
    //필드
    //자기 자신에 대한 클래스를 만듭니다.
    A a1 = new A(true);
    A a2 = new A(1);
    A a3 = new A("문자열");
    //생성자
    public A(boolean b){}
    A(int i){}
    private A(String s){}
}
/*
생성자의 접근 제한
생성자 접근 제한에 따라 생성자 호출 가능여부를 결정합니다.
public class ClassName {
    //public 접근제한
    public ClassName(...) {...}

    //protected 접근제한
    protected ClassName(...) {...}

    //default 접근제한
    ClassName(...) {...}

    //private 접근제한
    private ClassName(...) {...}
}
 */