package sec01.exam06;

public class SwitchNoBreakCaseExample {
    static void main(String[] args) {
        // 8 <= ... < 12 (4 + 8)
        int time = (int) (Math.random() * 4) + 8;
        System.out.println("[현재 시간: " + time + " 시]");

        switch (time) {//break가 없을 경우에는 순차적으로 아래로 내려갑니다.
            case 8:
                System.out.println("출근합니다.");
            case 9:
                System.out.println("회의를 합니다.");
            case 10:
                System.out.println("업무를 봅니다.");
            case 11:
                System.out.println("외근을 나갑니다.");
        }

    }
}
