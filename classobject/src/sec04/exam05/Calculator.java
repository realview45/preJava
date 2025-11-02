package sec04.exam05;
//메서드 오버로딩
public class Calculator {
    double areaRectangle(double width){
        return width*width;
    }
    double areaRectangle(double width, double height) {
        return width*height;
    }
}
/*
메서드 오버로딩
매개 변수의 타입, 개수, 순서 같은 경우 매개변수의 이름이 달라도 메서드 오버로딩이 아님에 주의해야합니다.
int divide(int x, int y) {...}
double divide(int boonja, int boonmo) {...}

정리하기
-선언부: 리턴 타입, 메서드 이름, 매개변수 선언
-void: 리턴값이 없는 메서드는 리턴 타입으로 void를 기술해야 함
-매개변수: 메서드 호출 시 제공되는 매개값이 대입되어 메서드 블록 실행 시 이용됨
-리턴문: 메서드 리턴값을 지정하거나 메서드 실행 종료를 위해 사용할 수 있음.
-호출: 메서드를 실행하려면 '메서드 이름(매개값. ..)' 형태로 호출
-오버로딩: 클래스 내에 같은 이름의 메서드 여러개 선언하는 것을 말함

*/
