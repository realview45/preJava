package sec03.exam01;

public class PromotionExample {
    static void main(String[] args) {
        // 자동 타입변환
        byte byteValue = 10;    //byte 리터럴을 byte 변수에 초기화
        int intValue =byteValue; //intValue를 선언함과 동시에 byteValue값을 읽어와 intValue에 초기화
        System.out.println("intValue: " + intValue);    //intValue를 읽어와 콘솔에 출력

        char charValue = '가';   //char 리터럴을 char 변수에 초기화
        intValue = charValue;   //charValue값을 읽어와 intValue에 저장
        System.out.println("가의 유니코드: " + intValue);

        intValue = 2147483647;      //intValue변수 주소에 50 값을 저장 -2^31~2^31-1의 허용범위를 갖는다.
        long longValue = intValue;  //long 타입의 변수를 선언함과 동시에 int 타입의 변수 값을 불러와 초기화
        System.out.println("longValue = " + longValue);

        longValue = -9223372036854775808L; //-2^63~2^63-1까지의 허용범위를 갖는다.
        float floatValue = longValue;   //float 타입의 변수를 선언함과 동시에 long타입 변수 값을 불러와 초기화
        System.out.println(longValue);  //longValue값을 읽어와 출력
        System.out.println("floatValue = " + floatValue);   //floatValue값을 읽어와 출력

        floatValue = 3.4e38f;    //1.4e-45~3.4e38의 허용범위를 갖는다.
        double doubleValue = floatValue;    //double타입의 변수를 선언함과 동시에 floatValue값을 읽어와 초기화
        //float와 double로 변경될 때 오차가 존재한다
        System.out.println("doubleValue = " + doubleValue); //doubleValue값을 읽어와 출력
    }
}
