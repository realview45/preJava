package sec02.exam05;

public class ForMultiplicationTableExample {
    static void main(String[] args) {
        for (int m = 2; m <= 9; m++)
        {
            System.out.println("***" + m + "단 ***");
            for (int n = 1; n<= 9; n++)//위의 for문 하나당 전체 for문이 반복됩니다.
            {
                System.out.println(m + " x " + n + " = " + (m*n));//구구단에서 m단이 콘솔에 출력됩니다.
            }
        }
    }
}
