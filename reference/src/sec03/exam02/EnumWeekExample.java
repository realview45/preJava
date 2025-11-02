package sec03.exam02;

import sec03.exam01.Week;//열거타입.java파일을 불러옵니다.

import java.util.Calendar;

public class EnumWeekExample {
    static void main(String[] args) {
        Week today = null;//Week에 열거타입을 불러옵니다.
        // 오늘의 요일을 int값으로 얻어옵니다.
        Calendar cal = Calendar.getInstance();//java.util에있는 클래스 중 하나입니다.
        // 캘린더 객체를 얻습니다.
        int week = cal.get(Calendar.DAY_OF_WEEK);//DAY_OF_WEEK이라는 상수를 가져옵니다.
        switch (week){
            case 1:
                today = Week.SUNDAY; break;
            case 2:
                today = Week.MONDAY; break;
            case 3:
                today = Week.TUESDAY; break;
            case 4:
                today = Week.WEDNESDAY; break;
            case 5:
                today = Week.THURSDAY; break;
            case 6:
                today = Week.FRIDAY; break;
            case 7:
                today = Week.SATURDAY; break;
        }
        System.out.println("오늘 요일: " + today);
        if (today == Week.SUNDAY) {
            System.out.println("일요일에는 축구를 합니다.");
        }else{
            System.out.println("열심히 자바 공부를 합니다.");
        }
    }
}
