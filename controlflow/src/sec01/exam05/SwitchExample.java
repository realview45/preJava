package sec01.exam05;

public class SwitchExample {
    static void main(String[] args) {
        int num = (int)(Math.random()*6) + 1; //Math.random() 0~1미만의 소수를 구합니다.
        //0*6<=num<1*6
        //0+1<=num<6+1
        //1<=num<7(정수)
        //1~6까지의 정수를 랜덤하게 생성하게 됩니다.
        switch (num) {
            case 1:
                System.out.println("1번이 나왔습니다");
                break;
            case 2:
                System.out.println("2번이 나왔습니다");
                break;
            case 3:
                System.out.println("3번이 나왔습니다");
                break;
            case 4:
                System.out.println("4번이 나왔습니다");
                break;
            case 5:
                System.out.println("5번이 나왔습니다");
                break;
            case 6:
                System.out.println("6번이 나왔습니다");
                break;
        }
    }
}
