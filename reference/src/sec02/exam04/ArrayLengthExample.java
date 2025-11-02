package sec02.exam04;

public class ArrayLengthExample {
    static void main(String[] args) {
        int[] scores = {83,90,87};
        int sum =0;
        for(int i=0;i<scores.length;i++){//.length필드를 사용하여 배열의 길이값을 불러옵니다.
            sum +=scores[i];            // 하드코딩이 아닌 동적으로 갯수를 증가시켜 개선하였습니다.
        }
        System.out.println("총합: " + sum);
        double avg = (double)sum/scores.length;
        System.out.println("평균: " + avg);

    }
}
