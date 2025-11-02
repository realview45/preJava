package sec01.exam08;

import java.util.Scanner;

public class SwitchStringExample {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String position = sc.nextLine();//문자열을 한줄로 받아와서 position에 초기화해줍니다.
        switch (position) {
            case "부장"://받은 문자열이 "부장"일 때 출력
                System.out.println("700만원");
                break;
            case "과장"://받은 문자열이 "과장"일 때 출력
                System.out.println("500만원");
                break;
            case "사원"://받은 문자열이 "사원"일 때 출력
                System.out.println("300만원");

        }
    }
}
