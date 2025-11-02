package sec04.exam02;

public class ComputerExample {
    static void main(String[] args) {
        Computer myCom = new Computer();
        
        int[] values1 = {1,2,3};
        int result1 = myCom.sum1(values1);
        System.out.println("result1 = " + result1);
        
        int result2 = myCom.sum1(new int[] {1,2,3,4,5});
        System.out.println("result2 = " + result2);

        int result3 = myCom.sum2(1,2,3);
        System.out.println("result3 = " + result3);

        int result4 = myCom.sum2(1,2,3,4,5);
        System.out.println("result4 = " + result4);

    }
}
/*
메서드의 매개변수(parameter) 선언
배열을 생성하지 않고 값의 목록만 넘겨주는 방식으로 되어있습니다.
int sum2(int ... values) {}
int result = sum2(1,2,3);
int result = sum2(1,2,3,4,5);
int[] values = {1,2,3};
int result = sum2(values);
int result = sum2(new int[] {1,2,3,4,5});

메서드 리턴(return)문
메서드 선언에 리턴 타입이 있는 메서드는 리턴문을 사용하여 리턴값 지정을 지정해야합니다.
return 리턴값;
return문의 리턴값은 리턴타입이거나 리턴타입으로 변환될 수 있어야 합니다.
int plus(int x, int y) {        byte plus(int x, int y) {
    int result = x + y;             byte result =  byte(x + y);
    return result;                  return result;
}                               }
리턴값이 없는 메서드는 리턴타입을 void로 작성합니다.
리턴 타입이 void로 선언된 메서드에서 값없이 return문만 사용하여 메서드 종료를 강제할 수 있습니다.
void run() {
    while(true){
        if(gas > 0) {
            System.out.println("달립니다.(gas잔량:" + gas + ")");
            gas -=1;
        }else {
            System.out.println("멈춥니다.(gas잔량:" + gas + ")");
            return; run()메서드 실행종료
        }
    }
}
 */