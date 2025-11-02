package sec05.exam02;

public class SingletonExample {
    static void main(String[] args) {
        //인스턴스 생성 불가합니다.
        //Singleton singleton = new Singleton();
                                //Singleton이라는 인스턴스를 통해서 객체를 얻어옵니다.
                                //모두 같은 객체를 바라봅니다.
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();
        if (singleton1 == singleton2){
            System.out.println("같은 객체입니다.");
        } else {
            System.out.println("다른 객체입니다.");
        }
    }

    //Singleton 객체를 하나 이용하는 클래스에 관한 예제입니다.
                //2인스턴스 멤버(Singleton)에 대해 뭔가 할 수 없습니다.
    public static class Singleton {
        //private: 이 클래스에서만 접근가능한 변수를 만듭니다.
        private static Singleton singleton = new Singleton();
        //생성자도 외부에서 쓸수 없게 private으로 선언합니다. 1인스턴스를 생성할 수 없습니다.
        private Singleton(){}
        static Singleton getInstance() {
            return singleton;
        }
    }
}
