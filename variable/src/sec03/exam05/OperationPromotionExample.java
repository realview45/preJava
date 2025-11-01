package sec03.exam05;

public class OperationPromotionExample {
    static void main(String[] args) {
        char charValue1 = 'A'; //char변수에 char 리터럴을 초기화
        char charValue2 = 1; //char변수에 정수리터럴을 초기화
        //char charValue3 = charValue1 + charValue2; // 정수를 포함한 연산을 대부분 정수값이 반환된다.
        int intValue = charValue1 + charValue2;
        System.out.println("intValue = " + intValue);// intValue값을 읽고 콘솔에 출력

        int intValue2 = 2147483647; //int변수에 정수리터럴을 초기화
        int intValue3 = intValue2 / 4 ; //정수끼리의 연산이므로 정수값이 반환된다.
        System.out.println("intValue3 = " + intValue3);


        double result2 = (double)intValue2 / 4; //실수로 값을 반환하려면 두개의 정수값모두 실수로 변환해준다.
        System.out.println("result = " + result2);

    }
}
