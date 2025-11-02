package sec05.exam02;

public class Singleton {
    private static Singleton singleton = new Singleton();
    private Singleton(){}
    static Singleton getInstance(){
        return singleton;
    }
}
/*
싱글톤(singleton)
전체 프로그램에서 단 하나의 객체만 만들도록 보장하는 코딩 기법입니다.
싱글톤 작성 방법
1. 클래스 외부에서 new 연산자를 통해 생성자 호출이 불가하도록 private접근제한자를 사용합니다.
2. 자신의 타입인 정적필드 선언 후 자신의 객체를 생성해 초기화 합니다.
3. 외부에서 호출할 수 있는 getInstance()를 선언합니다.
4. 정적 필드에서 참조하는 자신의 객체를 리턴합니다.
 */