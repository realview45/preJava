package sec01.exam03;

import java.util.Scanner;

public class IfElseIfElseExample {
    /*
조건식이 여러 개인 if문입니다. 처음 if문의 조건식이 false일 경우 다른 조건식의 결과에 따라 실행 블록을 선택합니다.
-if블록 끝에 else if문 추가
-else if문 개수는 제한이 없음
 */
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String inputData = sc.nextLine();
        int score = Integer.parseInt(inputData);
        if(score >= 90 & score <= 100) {   //입력정수가 90~100일때
            System.out.println("점수가 90~100입니다.");
            System.out.println("등급은 A입니다.");
        } else if (score >= 80){  //입력정수가 80~89일 때
            System.out.println("점수가 80~89입니다.");
            System.out.println("등급은 B입니다.");
        } else if (score >= 70){  //입력정수가 70~79일 때
            System.out.println("점수가 70~79입니다.");
            System.out.println("등급은 C입니다.");
        } else { //입력정수가 70미만일 때
            System.out.println("점수가 70미만입니다.");
            System.out.println("등급은 D입니다.");
        }
    }
}
