package sec01.exam04;

public class SupersonicAirplaneExample {
    static void main(String[] args) {
        SupersonicAirplane sa = new SupersonicAirplane();
        sa.takeOff();
        sa.fly();
        sa.flyMode = SupersonicAirplane.SUPERSONIC;
        sa.fly();
        sa.flyMode = SupersonicAirplane.NORMAL;
        sa.fly();
        sa.land();
    }
}
/* final 클래스와 final 메서드
final 키워드가 붙으면 해당 선언이 최종 상태이며 수정될 수 없음을 의미합니다.
클래스 및 메서드 선언 시 final 키워드를 사용하면 상속 여부에 영향을 줍니다.
결론부터 말하면 final 클래스는 상속할 수 없습니다. 즉 부모 클래스가 될 수 없어 자식클래스를 만들 수 없음을 의미합니다.
상속을 막을 때 final 키워드를 사용합니다.
public final class 클래스 { ... }
public final class String { ... }
public class NewString //불가능extends String { ... }

final 메서드는 재정의할 수 없습니다. 즉 부모 클래스에 선언된 final 메서드는 자식 클래스에서 재정의할 수 없습니다.
public final 리턴타입 메서드( [매개변수, ...]) { ... }

정리하기
상속: 부모 클래스의 필드와 메서드를 자식 클래스에서 사용할 수 있도록 합니다.
메서드 재정의: 부모 메서드를 자식 클래스에서 다시 정의하는 것을 의미합니다.
final 클래스: final 클래스는 부모 클래스로 사용할 수 없습니다.
final 메서드: 자식 클래스에서 재정의할 수 없는 메서드입니다.

확인 문제
자바는 다중 상속을 허용하지 않습니다.
부모의 메서드를 자식 클래스에서 오버라이딩(재정의) 할 수 있습니다.
부모의 private 접근 제한을 갖는 필드와 메서드는 상속의 대상이 아닙니다.
protected 멤버는 같은 패키지의 모든 클래스와 다른 패키지의 자식 클래스만 접근할 수 있습니다.
 */