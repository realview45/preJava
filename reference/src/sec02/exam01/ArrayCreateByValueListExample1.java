package sec02.exam01;
/*
배열(Array)
많은 양의 데이터를 적은 코드로 처리하는 배열에 대해 알아봅니다.
많은 양의 데이터를 다루는 프로그램의 예로 학생 30명의 성적을 저장하고 평균값을 구한다고 생각해봅시다.
int score1 = 83;            int sum = score1;
int score2 = 90;            sum += score2;
int score3 = 87;            sum += score3;
...                         ...
int score30 = 75;           sum += score30;
                            int avg = sum / 30;

데이터를 연속된 공간에 나열하고 각 데이터에 인덱스(Index)를 부여한 자료구조입니다.
같은 타입의 데이터만 저장할 수 있고, 한 번 생성된 배열은 길이를 늘리거나 줄일 수 없습니다.
(파이썬 넘파이 배열과 비슷합니다.)
앞선 예제를 score 배열로 만들면 다음과 모양이 같습니다.
                score 배열
인덱스         0 1 2 3 4 ... 29
같은 크기를 갖고, 같은 주소값의 크기만 늘려가면서 접근
for문을 이용해서 배열 처리할 수 있습니다.
int sum = 0;
for(int i=0;i<30;i++){
    sum += score[i];
}
int avg = sum / 30;

배열 변수 선언
배열을 담을 변수 선언은 대괄호를 사용해야 합니다. 대괄호의 위치는 아래와 같이 두 형태로 작성할 수 있습니다.
int[] intArray;             int intArray[];
double[] doubleArray;       double doubleArray[];
String[] strArray;          String strArray[];

참조할 배열 객체가 없는 경우 배열 변수는 null 값으로 초기화합니다.
타입[] 변수 = null;

배열 생성
배열 생성은 값 목록으로 생성할 수 있습니다.
타입[] 변수 = { 값0, 값1, 값2, 값3, ... };
int [] scores = new int[30];

값 목록을 이용해서 배열을 생성하는 방법입니다.
타입[] 변수 = { 값0, 값1, 값2, 값3, ... };  스택             5번지  힙
                                        5번지     ->참조   값0 값1 값2 값3
int scores = { 90, 95, 87, 93, ... };   scores[1] = 100

 */
public class ArrayCreateByValueListExample1 {
    static void main(String[] args) {
        //배열 참조 변수 선언과 동시에 값을 할당
        int[] scores = {83, 90, 87};
        System.out.println("score[0]: " + scores[0]);
        System.out.println("score[0]: " + scores[1]);
        System.out.println("score[0]: " + scores[2]);
        int sum = 0;
        //index 0~2까지 반복
        for (int i=0;i<3;i++){
            sum += scores[i];
        }
        System.out.println("총합: " + sum);
        double avg = (double) sum / 3;
        System.out.println("평균: " + avg);
    }
}
