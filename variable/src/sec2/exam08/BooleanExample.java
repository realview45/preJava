package sec2.exam08;

public class BooleanExample {
    static void main(String[] args) {
        boolean stop = true;  //boolean 리터럴을 boolean 변수에 초기화
        if (stop) {
            // stop 값이 true라면 실행 되는 코드 블록
            System.out.println("중지합니다.");
        }else {
            System.out.println("시작합니다.");
        }
    }
}
