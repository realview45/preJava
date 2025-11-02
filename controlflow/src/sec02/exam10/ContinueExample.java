package sec02.exam10;

public class ContinueExample {
    static void main(String[] args) {
        /*
continue문
continue문은 for, while, do-while문에서만 사용합니다. for문의 증감식이나 while, do-while문의 조건식으로 이동합니다.
continue문도 주로 if문과 함께 사용합니다.
for (...) {                     while (...) {               do {
    continue;                       continue;                   continue;
}                               }                           }while (...)
 */
        int i;
        for (i =1;i<=10;i++){
            if(i % 2 != 0){ //홀수일 때는 for문으로 돌아가 콘솔에 출력하지 않습니다.
                continue;
            }
            System.out.println(i); //짝수일 때 i값을 콘솔에 출력합니다.
        }
        i = 0;
        while (i<=10){
            i++;
            if(i % 2 != 0){ //홀수일 때는 while문 조건식으로 돌아가 콘솔에 출력하지 않습니다.
                continue;
            }
            System.out.println(i);//짝수일 때 i값을 콘솔에 출력합니다.
        }
        i =0;
        do {
            i++;
            if(i % 2 != 0){
                continue; //홀수일 때는 while문 조건식으로 돌아가 콘솔에 출력하지 않습니다.
            }
            System.out.println(i); //짝수일 때 continue를 만나지 않아 콘솔에 출력합니다.
        }while (i<=10);
    }
}
/*
switch문에 들어간 인수의 값에 따라 분기되는 문법입니다.
switch문
        인수
switch(변수){
    case 값1:        //변수가 값1일 경우
        실행문A
        break;
    case 값2:        //변수가 값2일 경우
        실행문B
        break;
    default:        //변수가 값1, 값2 모두 아닐 경우
        실행문C
위에서부터 찾고, break를 만나면 switch문을 빠져나가게 됩니다.
 */