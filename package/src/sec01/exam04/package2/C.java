package sec01.exam04.package2;

import sec01.exam04.package1.A;

public class C {
    public C() {
        A a = new A();
        a.field1 = 1;   //public필드
        //a.field2 = 2;   //default필드(패키지 내부에서만 사용가능)
        //a.field3 = 3;   //private필드(클래스 내부에서만 사용가능)

        a.method1();    //public메서드
        //a.method2();    //default메서드
        //a.method3();    //private메서드
    }
}
/*
Getter와 Setter 메서드
외부에서 객체 필드에 마음대로 접근할 경우 객체의 무결성이 깨질 수 있습니다.
Setter 메서드는 외부의 값을 받아 필드의 값을 변경하는 것이 목적입니다.
매개값을 검증하여 유효한 값만 필드로 저장할 수 있습니다.
Setter예제 필드값 설정
void setSpeed(double speed) {
    if(speed < 0) {
        this.speed = 0; <-매개값이 음수일 경우 speed필드에 0으로 저장하고,
        return;             메서드 실행 종료
    } else {
        this.speed = speed;
    }
}
Getter 메서드는 외부로 필드값을 전달하는 것이 목적입니다.
필드값을 가공해서 외부로 전달할 수도 있습니다.
double getSpeed() {
    double km = speed*1.6;  <- 필드값인 마일을 km단위로
    return km;                  환산 후 외부로 리턴
}
 */