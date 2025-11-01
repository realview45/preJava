package sec2.exam07;

public class FloatDoubleExample {
    static void main(String[] args) {
        //실수값 저장
        //float var1 = 3.14;  // double 타입의 리터럴을 float 변수에 대입하려고 했더니 컴파일 에러
        float var1 = 3.14f;   // float 타입의 리터럴을 float 변수에 대입
        double var2 = 3.14;   // double 타입의 리터럴을 double 변수에 대입

        //정밀도 테스트
        float var4 = 1.4e-45f; //float 타입의 허용범위는 1.4e-45~3.4e38입니다.
        double var5 = 4.9e-324; //double타입의 허용범위는 4.9e-324~1.8e308입니다.
        System.out.println("var1 = " + var1);
        System.out.println("var2 = " + var2);
        System.out.println("var4 = " + var4);
        System.out.println("var5 = " + var5);
    }
}
