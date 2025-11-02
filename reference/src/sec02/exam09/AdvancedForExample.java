package sec02.exam09;

public class AdvancedForExample {
    static void main(String[] args) {
        int[] scores = {95, 99, 22, 98, 85};

        int sum = 0;

        for(int score : scores) {//scores안의 변수들을 하나씩 꺼내서 score에 담아줍니다. 타입이 같아야 합니다.
            sum += score; //받아올 때마다 반복문을 실행합니다.
        }
        System.out.println("총합: " + sum);
        double avg = (double)sum / scores.length;
        System.out.println("평균: " + avg);

    }
}
/*
향상된 for문
향상된 for문을 활용하면 배열이나 컬렉션을 좀 더 쉽게 처리할 수 있습니다.
반복 실행위해 루프 카운터 변수나 증감식을 사용하지 않습니다.
         가져올 항목이 존재할 경우
            <-        <-
for (2타입변수 : 1배열) {         가져올 항목이 없을 경우 for문을 빠져나온다.
    3실행문;
}
int[] scores = {95, 71, 84, 93, 87};
int sum = 0;
for (int score : scores) {
    sum = sum + score;
}
System.out.println("점수 총합 = " + sum);
 */
//배열은 동일한 타입의 값들을 이용할 때 유용, 한번 길이가 고정되면 길이가 변할수 없고,
//    객체타입, 참조타입도 들어갈 수 있다