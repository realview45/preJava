package sec01.exam02.package2;
//접근제한자에 대한 예제입니다.
//import sec01.exam02.package1.A;
import sec01.exam02.package1.B;

public class C {
    //A클래스는 default가 접근제한자로 사용
    //B클래스는 public이 접근제한자로 사용
    //A a;//클래스를 가져올 수 없습니다.
    B b;//import를 통해서 클래스를 가져올 수 있습니다.

}
