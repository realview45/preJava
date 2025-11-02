package sec02.exam03;

public class ForSumFrom1To100Example2 {
    static void main(String[] args) {
        int sum =0;
        int i = 0; //먼저 i 값을 초기화

        for (i=1;i<=100;i++){ //밖에서 만든 변수도 가져다 쓸 수 있습니다.
            sum +=i;
        }
        System.out.println("sum = " + sum);
    }
}
