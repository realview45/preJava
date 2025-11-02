package sec01.exam01;

import java.util.Scanner;

public class IfExample {
    static void main(String[] args) {
            /*
    자바 프로그램은 main()메서드의 시작 중괄호 {에서 끝 중괄호}까지 위에서부터 아래로 실행하는 흐름을 가지고 있습니다.
    이러한 실행흐름을 개발자가 원하는 방향으로 바꿀 수 있도록 해주는 것을 흐름 제어문 혹은 제어문이라고 합니다.
    제어문의 종류에는 조건문과 반복문이 있습니다.

    조건문
    조건식에 따라 다른 실행문을 실행하기 위해 사용합니다.
        -if 문: 조건식 결과의 true. false 여부에 따라 실행문 결정
    if (조건식) {
    //조건식이 true일때
        실행문A
    }
    //조건식이 false일때
    실행문B
        -if-else문
    if (조건식) {
    //조건식이 true일때
        실행문A
    } else {
    //조건식이 false일때
        실행문B
    }
    실행문C
        조건식 결과에 따라 블록 실행 여부가 결정됩니다.
            조건식에 올 수 있는 요소
        - true / false 값을 산출하는 연산식
        - boolean 타입변수
        중괄호 블록은 조건식이 true일 때 실행됩니다.
        - 실행할 문장이 하나뿐인 경우 생략 가능

        -switch문: 변수의 값에 따라 실행문 결정
    switch(변수) {
        case 값1: //변수가 값1일 경우
            실행문A
            break;
        case 값2: //변수가 값2일 경우
            실행문B
            break;
        default:
            실행문C
     }
     */
        Scanner scanner = new Scanner(System.in);//스캐너메서드를 불러와 입력장치를 넣어주어서 스캐너를 불러옵니다.
        String inputData = scanner.nextLine();//inputData에 문자열 한줄입력을 저장합니다.
        int score = Integer.parseInt(inputData);//str타입을 int타입으로 변경해줍니다.
        if (score >= 90) {
            //if문의 조건식의 결과가 true라면 실행
            //if문의 조건식의 결과가 false라면 실행하지 않습니다. (건너뜀)
            System.out.println("점수가 90점 이상입니다.");
            System.out.println("등급은 A입니다.");
        }
        if (score < 90) {
            System.out.println("점수가 90보다 작습니다.");
            System.out.println("등급은 B입니다.");
        }
    }
}
