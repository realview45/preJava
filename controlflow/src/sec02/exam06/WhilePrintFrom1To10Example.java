package sec02.exam06;

public class WhilePrintFrom1To10Example {
    static void main(String[] args) {
        /*
조건식에 따라 반복 여부를 결정할 경우 사용합니다.
-true일 경우 계속해서 반복
-false일 경우 반복 종료
조건식에는 주로 비교 연산식, 논리 연산식을 사용합니다.
             받을 boolean타입의 값을 논리 연산식 사용해서 이용
while (1.조건식) {
       //조건식이 true일경우
       //반복 영역
       2.실행문;
}
//조건식이 false일경우

 */
        int i = 1;
        while(i <= 10) {
            // i<=10(조건식)이 true일때
            System.out.println(i);
            i++;
        }
        // 조건식이 false일 때 i = 11
    }
}
