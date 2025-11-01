package sec03.exam04;

public class LongOperationExample {
    static void main(String[] args) {
        byte value1 = 10;
        short value2 =32767;
        char value3 = 65;
        int value4 = 2147483647;
        long value5 = 9000000000000000L;
        long result = value5 + value1 + value2 + value3 + value4;
        //순차적으로 계산하고, long 타입이 가장 범위가 넓기에 연산의 결과는 long타입으로 반환됩니다.
        System.out.println("result = " + result);
    }
}
