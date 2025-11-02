package sec04.exam02;
//배열을 파라미터로 하는 메서드 생성 예제
public class Computer {
    int sum1(int[] values) {
        int sum = 0;
        for (int value : values) {
            sum += value;

        }
        return sum;
    }

    int sum2(int ... values) {//int값을 바로바로 받아옵니다.
        int sum =0;
        for(int value: values) {
            sum += value;
        }
        return sum;
    }
}
