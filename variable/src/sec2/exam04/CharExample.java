package sec2.exam04;

public class CharExample {
    static void main(String[] args) {
        char c1 = 'A';  //char 리터럴 char 변수에 초기화
        char c2 = 65;   //정수 리터럴을 char 변수에 초기화
        char c3 = '\u0041'; //16진수 유니코드 리터럴을 char 변수에 초기화
        char c4 = '가';  //char 리터럴을 char 변수에 초기화
        char c5 = 44032;    //10진수 정수 리터럴을 char 변수에 초기화
        char c6 = '\uac00'; //16진수 유니코드 리터럴을 char 변수에 초기화

        //alt + shift + 방향키로 줄바꿈
        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
        System.out.println("c3 = " + c3);
        System.out.println("c4 = " + c4);
        System.out.println("c5 = " + c5);
        System.out.println("c6 = " + c6);
    }
}
