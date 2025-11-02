package sec02.exam08;
/*
break문은 for, while, do-while, switch문의 실행을 중지할 때 사용합니다. 주로 if문과 함께 사용합니다.
for (...) {   while (...) {
    1.                  1.
    break;              break;
}             }
2.            2.
do {          switch {
    1.          case ():
    break;      case (): 1. break;
}while          case ():
2.            }
              2.
반복문이 중첩되어 있을 경우에는 Label을 이용해서 바깥 반복문을 빠져나갈 수 있습니다.
for (...) {             Label: for (...) {
    for (...) {             for (...) {
        1.                      1.
        break;                  break Label;
    }                       }
    2.                   }
}                        2.

 */
public class BreakExample {
    static void main(String[] args) {
        while(true){
            int num = (int)(Math.random()*6) + 1; //1~6까지의 정수
            System.out.println("num = " + num);
            if (num == 6) { //6이 나온다면
                break;//while문을 빠져나옵니다.
            }
        }
        System.out.println("무인도를 빠져나왔습니다");
    }
}
