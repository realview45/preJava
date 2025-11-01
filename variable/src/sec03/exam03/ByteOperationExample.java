package sec03.exam03;

public class ByteOperationExample {
    static void main(String[] args) {
        byte x = 10;
        byte y = 20;
        //byte result = x + y; //byte의 산술연산은 정수타입으로 바뀌므로 컴파일 에러
        int result = x + y;
        System.out.println("result = " + result);


    }
}
