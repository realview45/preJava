package sec02.exam02;

public class ArrayCreateByValueListExample2 {
    static void main(String[] args) {
        //배열에 대한 참조 변수를 먼저 선언
        int[] scores;
        //scores = {83, 90, 87};
        scores = new int[] {83, 90, 87};
        int sum1 = 0;
        for (int i =0; i< 3; i++){ //3이라는 숫자는 하드코딩
            sum1 += scores[i];
        }
        System.out.println("총합: " +sum1);
        double avg1 = (double) sum1 / 3;
        System.out.println("평균: " +avg1);
    }
}
/*
    배열 변수를 선언한 뒤에는 다른 실행문에서 값 목록으로 배열 생성이 불가능합니다.
    int[] scores;
    scores = { 1,2,3} //컴파일에러
    배열 변수 미리 선언한 후 값 목록이 나중에 결정되는 경우에는 new 연산자를 사용하여 값 목록을 지정합니다.
    변수 = new 타입[] {값0, 값1, 값2, 값3, ...};
    String[] names = null;
    names = new String[] {"성춘향", "홍길동", "감자바"};

    배열생성
    new연산자로 배열을 생성하는 방법입니다.
    타입[] 변수 = new 타입[길이];


    배열 변수가 선언된 경우입니다.
    타입[] 변수 = null;
    int[] scores = new int[] {83, 90, 87};

    변수 = new 타입[길이];
    int[] scores;
    scores = new int[] {83, 90, 87};

    new 연산자로 배열을 처음 생성할 때는 배열을 자동적으로 기본값으로 초기화됩니다.
    분류          |          타입          |           초기값
    기본타입(정수)           byte[]                       0
                          char[]                   '\u0000'
                          short[]                       0
                          int[]                         0
                          long[]                        0L
    기본타입(실수)          float[]                       0.0F
                          double[]                      0.0
    기본타입(논리)          boolean[]                    false
    참조 타입              클래스[]                       null
                         인터페이스[]                    null

 */