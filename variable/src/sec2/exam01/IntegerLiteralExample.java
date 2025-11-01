package sec2.exam01;

public class IntegerLiteralExample {
    static void main(String[] args) {
        int var1 = 0b1011;      //2진수 0b or 0B로 시작이 되고 그뒤에는 0~1 사이의 숫자만 올 수 있다.
        int var2 = 0403;        //8진수 0으로 시작이 되고 그뒤에는 0~7 사이의 숫자만 올 수 있다.
        int var3 = 145;         //10진수
        int var4 = 0x15;        //16진수 0x or 0X로 시작이 되고 그뒤에는 0~f(F)사이의 숫자만 올수있다.
        System.out.println("var1 = " + var1);
        System.out.println("var2 = " + var2);
        System.out.println("var3 = " + var3);
        System.out.println("var4 = " + var4);
    }
}
