package sec01.exam03;

public class ContinueKeyCodeReadExample {
    static void main(String[] args) throws Exception{
        int keyCode;
        while(true){//f2키로 커서를 옮깁니다.
            keyCode = System.in.read(); //키코드 하나를 읽어옵니다.
            System.out.println("keyCode: " + keyCode); //키코드를 읽고 콘솔에 출력합니다.

        }
    }
}
