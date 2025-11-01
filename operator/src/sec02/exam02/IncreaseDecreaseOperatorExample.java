package sec02.exam02;

public class IncreasDecreaseOperatorExample {
    static void main(String[] args) {
        int x = 0;
        int y = 0;
        int z;

        System.out.println("-------------------------------");
        x++;//1
        ++x;//2
        System.out.println("x = " + x);//2
        System.out.println("-------------------------------");
        y--;//-1
        --y;//-2
        System.out.println("y = " + y);//-2
        System.out.println("-------------------------------");
        z = ++x + y++;//1,3,-1
        System.out.println("x = " + x);//3
        System.out.println("y = " + y);//-1
        System.out.println("z = " + z);//1
    }
}
