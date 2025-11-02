package sec02.exam07;

public class WhileSumFrom1To100Example {
    static void main(String[] args) {
        int sum = 0, i = 1;
        do
        {// i<= 100(조건식)이 true 일 때
            sum += i++; //sum에 i를 더한 후 i에 1을 더합니다.
        }while (i <= 100);
            // 조건식이 false 일 때 i=101일 때
        System.out.println("1부터100까지의 합은 " + sum);;
    }
}
/*
조건식에 의해 반복 실행하는 점에서 while문과 동일합니다.
다만 블록 내부 실행문을 우선 실행하고 그 결과에 따라 반복 실행 여부를 결정합니다.
do {
    (1.실행문)최초 실행 반복 영역
    //조건식이 true일경우
}while (2.조건식);
//조건식이 false일경우
*/

