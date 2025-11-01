package sec01.exam02;

public class KeyCodeExample {       //read()
    static void main(String[] args) throws Exception {
        /*
        키코드
        키보드에서 키를 입력할 때 프로그램에서 숫자로 된 키코드를 읽습니다.
        System.in의 read()를 사용합니다. 얻은 키코드는 대입 연산자를 사용하여 int 변수에 저장합니다.
                            입력장치에서
        int keyCode = System. + in. + read();
                    시스템이 가지고있는  입력된 키코드값 하나(int)를 읽어라.
                  <-읽은 키코드를 변수에 저장
        */
        int keyCode;        //java.io.IOException
        keyCode = System.in.read(); //값을 하나 입력받는다.
        System.out.println("keyCode: " + keyCode); //ctrl + D를 눌러 코드를 복사합니다.
        keyCode = System.in.read();
        System.out.println("keyCode: " + keyCode);
        keyCode = System.in.read();
        System.out.println("keyCode: " + keyCode);
        //k,enter 107,10 k 107

        //단점: 2개 이상의 키가 조합된 한글을 읽을 수 없습니다., 키보드로 입력된 내용을 통문자열로 읽을 수 없습니다.
    }
}
