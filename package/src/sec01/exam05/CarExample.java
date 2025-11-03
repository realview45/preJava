package sec01.exam05;

public class CarExample {
    static void main(String[] args) {
        Car myCar = new Car();
        myCar.setSpeed(-50);
        System.out.println("현재 속도: " + myCar.getSpeed());
        myCar.setSpeed(60);

        System.out.println("현재 속도: " + myCar.getSpeed());
        if(!myCar.isStop()) {//멈춘상태가 아니라면
            myCar.setStop(true);//멈춥니다. 스피드가 0이 됩니다.
        }

        System.out.println("현재 속도: " + myCar.getSpeed());
    }
}
/*
정리하기
패키지 선언: 해당 클래스 또는 인터페이스가 어떤 패키지에 속할 것인지를 선언.
package 상위패키지.하위패키지;
import문: 다른 패키지에 소속하는 클래스와 인터페이스를 사용할 경우 필요
import 상위패키지.하위패키지.클래스이름;
import 상위패키지.하위패키지.*;
접근 제한자: 클래스, 인터페이스, 그리고 멤버들의 사용을 제한할 경우 사용합니다.
접근 제한   |       적용 대상           |       접근할 수 없는 클래스
public      클래스, 필드, 생성자, 메서드               없음
protected   필드, 생성자, 메서드            자식 클래스가 아닌 다른 패키지에 소속된 클래스
default     클래스, 필드, 생성자, 메서드     다른 패키지에 소속된 클래스
private     필드, 생성자, 메서드            모든 외부 클래스

Getter/Setter:                      카멜케이스
필드 값을 외부로 리턴하는 메서드를 Getter(getXXX(), isXXX())
외부에서 값을 받아 필드값을 변경하는 메서드를 Setter (setXXX())
 */