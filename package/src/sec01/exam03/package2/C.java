package sec01.exam03.package2;

import sec01.exam03.package1.A;

public class C {
    A a1 = new A(true);//public생성자 다른 패키지 사용가능
    //A a2 = new A(1);//default생성자 다른 패키지 사용불가
    //A a3 = new A("문자열");//private생성자 다른 클래스 사용불가
}
