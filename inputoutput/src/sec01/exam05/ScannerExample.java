package sec01.exam05;

import java.util.Scanner;//Scanner 클래스

public class ScannerExample {
    static void main(String[] args) {
        /*
        자바가 제공하는 Scanner 클래스를 이용하면 입력된 통문자열을 읽을 수 있습니다.
                생성된 Scanner를 변수에 저장
                        <-
        Scanner scanner = new Scanner(System.in);
        스캐너변수선언         시스템 입력 장치로부터 읽는 Scanner 생성

                읽은 문자열을 String변수에 저장
                        <-
        String inputData = scanner.nextLine();
        String변수선언      엔터키 이전까지 입력된 문자열을 읽음
         */
        //alt + Enter로 Scanner메서드를 사용하는 데 필요한 클래스를 가져옵니다.
        Scanner scanner = new Scanner(System.in);//System.in(입력장치)가 필요합니다.
        String inputData;
        while(true){
            inputData = scanner.nextLine();//Scanner의 객체안에 nextLine메서드가 존재합니다.
                                                //이를 통해 문자열을 한줄씩 받을 수 있습니다.
                                                //입력받은 문자열을 String 변수 inputData에 저장합니다.
            System.out.println("입력된 문자열: \"" + inputData + "\"");
            if (inputData.equals("q")){ //입력받은 문자열이 q라면 while문을 빠져나옵니다.
                break;
            }
        }
        System.out.println("종료합니다.");
    }

}
