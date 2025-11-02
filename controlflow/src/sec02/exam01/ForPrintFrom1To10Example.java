package sec02.exam01;

public class ForPrintFrom1To10Example {
    static void main(String[] args) {
        /*
반복문
반복문은 for문, while문, do-while문이 있습니다.
-for문은 반복 횟수를 알고 있을 때 주로 사용합니다.
-while문은 조건에 따라 반복할 때 주로 사용합니다.
-do-while문은 while문과 유사하나 조건을 나중에 검사합니다.

for문
for문은 주어진 횟수만큼 반복하고 싶을 경우 사용합니다.
for(1.초기화식;2.조건식;4.증감식){
    3.실행문;  //조건식이 true일 경우
              //반복 영역
}
//조건식이 false일 경우

int sum =0;
for (int i=1;i<=100;i++){
    sum += i;
}
System.out.println("1~100의 합:" + sum);

 */
        for (int i=1;i<=10;i++){
            System.out.println("i = " + i);
        }
    }
}
