package sec2.exam06;

public class EscapeExample {
    static void main(String[] args) {
        System.out.println("번호\t이름\t직업");
        System.out.print("행 단위 출력 \n"); //\n으로 ln기능을 합니다
        System.out.print("행 단위 출력 \n"); //ctrl + d로 행 복사
        System.out.println("우리는 \"개발자\"입니다.");  //"와 \를 사용하려면 앞에\를 붙여줍니다.
        System.out.print("봄\\여름\\가을\\겨울");
    }
}
