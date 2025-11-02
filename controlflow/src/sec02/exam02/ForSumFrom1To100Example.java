package sec02.exam02;

public class ForSumFrom1To100Example {
    static void main(String[] args) {
        int sum =0;
        for (int i =1; i<=100;i++){ //int i=1 -> i<=100(조건식)이 true일때 -> sum +=i -> i++->
                                                // i<=100 -> sum+=i ...
            sum +=i;
        }
        //조건식이 false일 때
        System.out.println("1~100까지의 합은" + sum);
    }
}
