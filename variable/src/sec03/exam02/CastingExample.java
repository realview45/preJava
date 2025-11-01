package sec03.exam02;

public class CastingExample {
    static void main(String[] args) {
        //강제타입변환
        int intValue = 65; //int타입을 선언함과 동시에 정수 리터럴로 값을 초기화
        char charValue = (char)intValue; //charValue를 선언함과 동시에 intValue의 값을 불러와 강제타입변환후 초기화
        System.out.println("charValue = " + charValue); //charValue 값을 불러와 콘솔에 출력

        long longValue = 2147483647L; //long타입을 선언함과 동시에 long 리터럴로 값을 초기화
        intValue = (int) longValue; //intValue 변수에 longValue를 int타입으로 강제타입변환 후 초기화
        System.out.println("intValue = " + intValue);

        double doubleValue = 9223372036854775807L; //double타입을 선언함과 동시에 long 리터럴로 값을 초기화
        longValue = (long) doubleValue; //longValue 변수에 double타입을 long타입으로 강제타입변환 후 초기화
        System.out.println("longValue = " + longValue);


    }
}
