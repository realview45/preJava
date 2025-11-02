package sec01.exam04;

public class QStopExample {
    static void main(String[] args) throws Exception{
        int keyCode;
        while(true){
            keyCode = System.in.read(); //키값을 하나 읽어옵니다.
            System.out.println("keyCode: " + keyCode); //keyCode를 읽어와 콘솔에 출력합니다.

            if (keyCode == 113) {
                break; //키코드가 113(q)이라면 while문을 빠져나옵니다.
            }
        }
        System.out.println("종료합니다."); //q를 눌러 빠져나오면 콘솔에 출력해줍니다.

    }
}
