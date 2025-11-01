package sec03.exam01;
//Hello.java를 실행하면 바이트코드가 생성됨과 동시에 코드를 실행함
//좌측의 탐색기에 out이라는 폴더가 생성된 것을 확인할 수 있는데 그 안에 Hello.class파일이 생김(컴파일 되었음)
//javac로 컴파일해서 클래스 파일을 만들고, 결과를 보여줌
public class Hello {
    static void main(String[] args) { //메인메서드
        System.out.println("Hello World!"); //system.out.println이라는 메서드를 호출 문자열을 전달
    }
}
