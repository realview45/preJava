package sec03.exam07;

public class PrimitiveAndStringConversionExample {
    static void main(String[] args) {
        //문자열을 기본타입으로 강제 타입 변환
        int intValue = Integer.parseInt("10");
        double doubleValue = Double.parseDouble("3.14");
        boolean booleanValue = Boolean.parseBoolean("true");
        System.out.println("intValue = " + intValue);
        System.out.println("doubleValue = " + doubleValue);
        System.out.println("booleanValue = " + booleanValue);
        //기본타입을 문자열으로 강제변환
        String str1 = String.valueOf(intValue);
        String str2 = String.valueOf(doubleValue);
        String str3 = String.valueOf(booleanValue);
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);
        System.out.println("str3 = " + str3);
    }
}
