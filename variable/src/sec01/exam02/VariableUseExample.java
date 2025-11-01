package sec01.exam02;

public class VariableUseExample {
    static void main(String[] args) {
        //변수 선언과 통시에 3과 5라는 리터럴을 초기화
        int hour = 3;
        int minute = 5;

        //변수 hour, minute값을 읽고 시간과 분을 콘솔에 출력
        System.out.println(hour + "시간" + minute + "분");

        //변수 totalMinute을 선언함과 동시에 hour와 minute 변수들을 읽고 산술 연산을 수행
        int totalMinute = hour * 60 + minute;
        //totalMinute 값을 읽고 콘솔에 출력
        System.out.println("totalMinute = " + totalMinute);
    }
}
