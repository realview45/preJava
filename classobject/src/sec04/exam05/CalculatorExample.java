package sec04.exam05;

public class CalculatorExample {
    static void main(String[] args) {
        Calculator myCalc = new Calculator();
        //정사각형의 너비
        double result1 = myCalc.areaRectangle(10);
        System.out.println("한변의 길이가 10인 정사각형의 너비 = " + result1);//100.0
                        //int타입을 받아도 double의 매개변수를 로 형변환되어 출력됩니다.
        //직사각형의 너비
        double result2 = myCalc.areaRectangle(10,8.3);
        System.out.println("너비가 10이고 높이가 8.3인 직사각형의 너비 = " + result2);//83.0
    }
}
