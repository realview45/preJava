package sec01.exam02;

import java.util.Scanner;

public class IfElseExample {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputData = scanner.nextLine();
        int score = Integer.parseInt(inputData);
        if(score >= 90) {   //입력정수가 90이상일때
            System.out.println("점수가 90보다 큽니다.");
            System.out.println("등급은 A입니다.");
        } else{  //입력정수가 90미만일 때
            System.out.println("점수가 90보다 작습니다.");
            System.out.println("등급은 B입니다.");
        }
    }
}
