package sec01.exam07;


public class SwitchCharExample {
    static void main(String[] args) throws Exception{
        int grade;
        grade = System.in.read();//문자 하나만 불러옵니다.
        switch ((char)grade) {//int를 char타입으로 형변환합니다.
            case 'A':
            case 'a':
                System.out.println("우수 회원입니다.");
                break;
            case 'B':
            case 'b':
                System.out.println("일반 회원입니다.");
                break;
            default:
                System.out.println("손님입니다.");
        }
    }
}
