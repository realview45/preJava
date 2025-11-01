package sec03.exam06;

public class StringConcatExample {
    static void main(String[] args) {
        //숫자연산
        int value = 10 + 2 + 8; //모두 숫자일경우 덧셈 연산을 합니다.
        System.out.println("value = " + value); //20
        //결합연산
        String str1 = 10 + 2 + "8"; //하나가 문자열일 경우 나머지 피연산자도 문자열로 자동 변환됩니다
        System.out.println("str1 = " + str1); //128

        String str2 = 10 + "2" + 8;
        System.out.println("str2 = " + str2); //1028

        String str3 = "10" + 2 + 8;
        System.out.println("str3 = " + str3); //1028

        String str4 = "10" + (2 + 8);
        System.out.println("str4 = " + str4); //1010
    }
}
