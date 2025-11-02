package sec02.exam05;
/*
명령 라인 입력
main() 메소드의 String[] args 매개변수
실행할 때 명령라인 매개값을 주지 않았을 경우, 길이 0인 String 배열 생성 후 main()메서드가 호출됩니다.
String[] args = {};
          main() 메서드 호출시 전달 ↓
public static void main(String[] args) {

main() 메서드의 String[] args 매개변수
실행할 때 명령라인 매개값을 주었을 경우입니다.
[JDK 11 이후 버전] java -p, -m 모듈명/패키지.클래스 문자열0 문자열1 문자열2 ... 문자열n-1
[JDK 8 이전 버전] java 패키지.클래스 문자열0 문자열1 문자열2 ... 문자열n-1
                                이 문자열들이 args로 main메서드안에 전달이 됩니다.
 */
public class MainStringArrayArgumentExample {
    static void main(String[] args) {
        if(args.length < 2) {
            System.out.println("값의 수가 부족합니다.");
            System.exit(0); // 프로그램 종료
        }
        String strNum1 = args[0];
        String strNum2 = args[1];

        int num1 = Integer.parseInt(strNum1);
        int num2 = Integer.parseInt(strNum2);

        int result = num1 + num2;
        System.out.println(num1 + " + " + num2 + " = " + result);
    }
}
/*
    args값 넘겨주기 run -> edit configurations
 */

/*
다차원 배열, 2차원 배열
2차원 배열은 대괄호가 2차례 연속해서 사용해서 생성합니다.
앞의 대괄호의 숫자가 행의 숫자, 뒤의 대괄호의 숫자가 열의 숫자가 됩니다.
int[][] scores = new int[2][3];
        열
             0       1       2
행      0  (0,0)    (0,1)   (0,2)
       1   (1,0)    (1,0)   (1,2)
1차원 배열이 다시 1차원 배열을 참조하는 구조입니다.
                힙 영역
                        int 타입 배열A
       ->               length:2 0 1
스택영역        int 타입 배열B↓      int 타입 배열C↓
scores        length:3 0 1 2     length:3 0 1 2

scores.length //2(배열A의 길이)
scores[0].length //3(배열B의 길이)
scores[1].length //3(배열C의 길이)

배열안에 배열을 갖는다
다음과 같이 열을 비우고 열의 길이를 상이하게 지정할 수도 있습니다.
행렬과 다른점은 서로 다른 배열의 길이를 넣을 수도 있습니다.
int[][] scores = new int[2][];
scores[0] = new int[2]; 0 1
scores[1] = new int[3]; 0 1 2
                        힙 영역
                        int 타입 배열A
       ->               length:2 0 1
스택영역        int 타입 배열B↓      int 타입 배열C↓
scores        length:2 0 1        length:3 0 1 2

scores.length //2(배열A의 길이)
scores[0].length //2(배열B의 길이)
scores[1].length //3(배열C의 길이)

값 목록을 이용한 2차원 배열도 생성 가능합니다.
타입[][]변수 = { {값1, 값2, ...}, {값1, 값2, ...}, ...};
                그룹 0 값목록     그룹 1 값목록
int[][]scores = {{95,80}, {92, 96}};
int score = scores[0][0]; //95
int score = scores[1][1]; //96

객체를 참조하는 배열, 참조 타입 배열
참조 타입 배열은 요소에 값(정수, 실수, 논리값)을 저장하지 않고, 객체의 번지를 가지고 있습니다.
같은 타입의 배열을 만듭니다.
String[] strArray = new String[3];
strArray[0] = "Java";
strArray[1] = "Java";
strArray[2] = new String("Java");

스택 영역               힙 영역
strArray              String타입 배열 객체
                      length: 3
             ↓↓         0 1 2       ↓
             String객체         String 객체
             Java              Java
strArray[0] == strArray[1] //true 같은객체를 참조
strArray[0] == strArray[2] //false 다른객체를 참조
strArray[1] == strArray[2] //false 다른객체를 참조

 */