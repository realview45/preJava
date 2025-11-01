package sec01.exam03;

public class VariableExchangeExample {
    static void main(String[] args) {
        //x와 y변수를 선언함과 돋시에 3과 5라는 리터럴을 초기화해주었습니다.
        int x = 3;
        int y = 5;
        //x와 y변수를 읽고 콘솔에 출력했습니다.
        System.out.println("x:"+x+", y:" + y);

        //temp라는 변수를 사용해 값을 임시로 담아두고, x와 y의 값을 바꾸어주었습니다.
        int temp = x;   //temp =3
        x = y;         //x=5
        y= temp;    //y=3
        System.out.println("x:"+x+", y:"+y);
    }
}
