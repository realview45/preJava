package sec02.exam09;

public class BreakOuterExample {
    static void main(String[] args) {
        Outer://Label의 이름입니다.
        for(char upper='A'; upper<='Z'; upper++){
            for(char lower = 'a';lower <= 'z'; lower ++){
                System.out.println(upper + "-" + lower);
                if(lower == 'g') {
                    break Outer;//Outer라는 라벨을 빠져나갑니다
                }
            }
        }
        // A-a...A-g
    }
}
