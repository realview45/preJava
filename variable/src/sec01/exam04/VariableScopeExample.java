package sec01.exam04;

public class VariableScopeExample {
    static void main(String[] args) {
        int v1 = 15;
        if (v1 > 10) {
            // if문의 조건식의 결과값이 true일 때 실행되는 부분
            int v2;
            v2 = v1 -10;
        }   //이 if문의 블록을 나타내는 중괄호가 끝나는 부분부터 중괄호 안에서 선언되었던 변수 v2는 사용할 수 없습니다.
        //v2라는 변수는 선언된 if 메서드 밖에서 사용됐기 때문에 사용할 수 없습니다.
        //int v3 = v1 + v2 + 5;
    }
}
