package sec05.exam03;

public class PersonExample {
    static void main(String[] args) {
        Person p1 = new Person("999999999", "홍길동");
        System.out.println(p1.nation);
        System.out.println(p1.ssn);
        System.out.println(p1.name);

        //final 변수이므로 변경할 수 없습니다.
        //p1.nation = "USA";
        //p1.ssn = "12345";
        p1.name = "임꺽정";
    }
}
/*
final 필드와 상수
final 필드는 초기값이 저장되면 최종값이 되어 프로그램 실행 도중 수정이 불가능합니다.
final 타입 필드 [= 초기값];
final 필드의 초기값 주는 방법
- 단순 값일 경우 필드 선언 시 초기화(주로 정적 필드(상수)일 경우)
- 객체 생성 시 외부 데이터로 초기화가 필요한 경우 생성자에서 초기화합니다.(주로 인스턴스 필드일 경우)

인스턴스 final 필드: 객체에 한번 초기화된 데이터를 변경 불가로 만들 경우에 사용합니다.
정적 final 필드(관례적으로 모두 대문자로 작성): 불변의 값인 상수를 만들 경우: ex) ㅖㅑ
static final 타입 상수 = 초기값; //상수로서 사용

static final double PI = 3.14159;
static final double EARTH_RADIUS = 6400;
static final double EARTH_AREA = 4 * Math.PI * EARTH_RADIUS * EARTH_RADIUS;
 */