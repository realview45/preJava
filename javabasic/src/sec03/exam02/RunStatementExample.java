package sec03.exam02;

public class RunStatementExample {
    static void main(String[] args) {
        //초기화하지 않은 변수는 메모리의 값에서 읽을 수 없다
        int x;
        int y = 2;  //변수 y를 선언하고 2를 저장
        //int result = x + y; //변수 result를 선언하고 x와 y를 더한 값을 저장
        //System.out.println(result); //3

        //변수끼리 값 복사하기
        x = y;

        /*
        변수의 범위
        메서드 블록 내에서 선언된 변수를 로컬변수(Local Variable)라고 합니다.
        로컬 변수는 메서드 블록 내에서만 사용가능하고 메소드 실행이 끝나면 자동 삭제됩니다.
        ex) main메서드 내의 변수들은 밖에서 쓸 수 없습니다.
        해당 중괄호 블록 내에서만 사용가능합니다.
        메서드 블록 첫머리에서 선언하는 것이 바람직합니다.
         */
        //리터럴은 소스코드에서 프로그래머에 의해 직접 입력된 값을 의미합니다.

        /*
        변수의 타입
        변수 타입에 따라 변수에 저장할 수 있는 값의 종류와 허용 범위가 달라집니다.
        그래서 타입의 종류와 허용 범위에 대해서 학습합니다.


        기본 타입(Primitive Type)
        자바 언어는 정수, 실수, 논리값을 저장하는 총 8개의 기본 타입을 제공합니다.
            정수 타입: byte, char, short, int, long
                byte    1byte== 8bit    -2^7~(2^7-1)    -128~127
                short   2byte   16bit   -2^15~(2^15-1)  -32,768~32,767
                char    2byte   16bit   0~(2^16-1)      0~65,535(유니코드)
                int     4byte   32bit   -2^31~(2^31-1)  -2,147,483,648~2,147,483,647
                long    8byte   64bit   -2^63~(2^63-1)  -9,223,372,036,854,775,808~9,223,372,036,854,775,807
            int로 보통사용

                char 타입
                        하나의 문자를 저장할 수 있는 타입입니다. 작은 따옴표로 감싼 문자 리터럴은 유니코드로 변환되어 저장됩니다.
                        ==>char 타입은 정수타입입니다. 10진수 또는 16진수 형태의 유니코드로 저장 가능합니다.
                        char var1 = 'A';
                        char c = 65;
                        char c = 0x0041;
                        // char var2 = "A";
                        // char s = 'Sd';
            실수 타입: float, double
            논리 타입: boolean
         */
        /*
            2진수     0b또는 0B로 시작하고 0과 1로 구성됩니다.
            8진수     0으로 시작하고 0~7 숫자로 구성됩니다.
            10진수    소수점이 없는 0~9 숫자로 구성됩니다.
            16진수    0x또는 0X로 시작하고 0~9 숫자와 A, B, C, D, E, F 또는 a, b, c, d, e, f로 구성
                0x2A0F  =  10767
         */
        /*
            이스케이프 문자
            이스케이프 문자를 사용해서 특정문자를 표현하거나, 문자열의 출력을 제어할 수 있습니다.
            예)문자열 내부에 "문자 포함
            String str = "나는 \"자바\"를 좋아합니다.";
            System.out.println(str);
            예)문자열 출력 제어
            String str = "번호\t이름\t나이";
            String str = "홍길동\n감자바";
            \t      탭만큼 띄움
            \n      줄 바꿈(라인 피드)
            \r      커서를 맨 앞으로 가져옴(캐리지리턴)
            \"      "출력
            \'      '출력
            \\      \출력
            \u0x 16진수 16진수 유니코드에 해당하는 문자 출력
         */
        /*
            실수 타입
            소수점이 있는 실수 리터럴을 저장할 수 있는 타입에는 float와 double이 있습니다.
            고정 소수점방식의 자료형으로 정확하게 소수점을 표현할 수 없는 구조적 특징으로 정밀도를 적어줍니다.
            둘 간의 메모리 사용크기와 허용 범위 수가 다릅니다.
            타입     메모리사용크기     저장되는 값의 허용범위(양수기준)   정밀도(소수점이하 자리)
            float   4byte   32bit   (1.4*10^-45)~(3.4*10^38)       7자리
                                    1.4e-45~3.4e38
            double  8byte   64bit   (4.9*10-324)~(1.8*10^308)     15자리
                                    4.9e-324~1.8e308
            double을 기본으로 사용 e랑f는 대소문자 구분X
            //float var = 3.14;
            //float var = 3e3;
            double var = 3.14;
            float var = 3.14f;
            float var = 3.14F;


            실수 리터럴
            0.25, -3.14
            5e2 -> 5.0 * 10^2 = 500.0
            0.12E-2 -> 0.12 * 10^-2 =0.0012

            논리 타입
            참과 거짓에 해당하는 true와 false 리터럴을 저장하는 타입입니다. 대소문자 구분
            제어문의 실행흐름을 변경할 때 사용합니다.
            boolean stop = true;
            boolean state = false;
         */
        /*
            타입 변환
            데이터 타입을 다른 데이터 타입으로 변환하는 것을 말합니다.
            - byte타입 -> int타입
            - int타입 -> byte타입
            - double타입 -> int타입
            - String타입 -> int타입
            변수 값을 다른 타입의 변수에 저장할 때 타입 변환이 발생할 수 있습니다.
            byte a = 10;
            int b = a;

            자동 타입 변환(promotion)
            값의 허용 범위가 작은 타입이 큰 타입으로 저장될 경우에 자동 타입 변환이 가능합니다.
            큰 허용범위 타입 = 작은 허용 범위 타입
                       <-자동 타입 변환
            byte < short < int < long < float < double
            char타입의 경우 int타입으로 자동변환되면 유니코드 값이 int타입에 저장됩니다.
            char charValue = 'A';
            int intValue = charValue;   //65가 저장됩니다.

            byte byteValue = 65;
            char charValue = byteValue; //char는 정수타입이므로 컴파일 에러

            강제 타입 변환(casting)
            큰 허용 범위 타입을 작은 허용 범위 타입으로 강제로 나누어 한 조각만 저장합니다.
            작은 허용 범위 타입 = (작은 허용 범위 타입) 큰 허용 범위 타입

            int intValue = 10;
            byte byteValue = (byte) intValue;

            int intValue = 65;
            char charValue = (char) intValue;
            System.out.println(charValue);

            소수점 이하 부분 버리고 정수 부분만 저장할 때 실수 타입을 정수 타입으로 강제 변화
            double doubleValue = 3.14;
            int intValue = (int) doubleValue;   //intValue는 정수부분인 3만 저장됩니다.


            정수 연산에서의 자동 타입 변환
            정수 타입 변수가 산술 연산식에서 피연산자로 사용되는 경우,
            byte, char, short타입의 변수는 int타입으로 자동변환됩니다.
            int가 빠르기 때문
            byte x = 10;
            byte y = 20;
            //byte result = x + y;  연산식의 결과가 int로 변환되기 때문에 안된다.
            int result = x + y;

            정수연산에 사용하는 변수는 int타입으로 선언하는 것이 효과적

            피연산자 중 하나가 long 타입이면 다른 피연산자는 long 타입으로 자동변환됩니다.
            long result = long 타입   연산자(+,-,*,/,%)  byte,char,short,int 타입

            실수 연산에서의 자동 타입 변환
            피연산자 중 하나가 double 타입일 경우 다른 피연산자도 double 타입으로 자동변환됩니다.
            int intValue = 10;
            double doubleValue = 5.5;
            int result = intValue + (int) doubleValue; //result에 15가 저장됨

            정수 연산의 결과를 실수로 저장할 때 주의할 점
            정수 연산의 결과는 정수입니다.
            int x = 1;
            int y = 2;
            double result = x / y;
            System.out.println(result);
            정수 간의 나눗셈 결과를 실수 타입으로 얻으려면 실수 연산으로의 변환이 필요합니다.

            -방법 1
            int x = 1;
            int y = 1;
            double result = (double) x / y;
            System.out.println(result);

            -방법 2
            int x = 1;
            int y = 2;
            double result = x / (double) y;
            System.out.println(result);

            -방법 3
            int x = 1;
            int y = 2;
            double result = (double) x / (double) y;
            System.out.println(result);

            + 연산
            피연산자가 모두 숫자일 경우 덧셈 연산을 합니다.
            피연산자 중 하나가 문자열일 경우 나머지 피연산자도 문자열로 자동 변환되고 문자열 결합 연산을 합니다.
            int value = 3 + 7; -> int value = 10;
            String str = "3" + 7; -> String str = "3" + "7"; -> String str = "37";
            String str = 3 + "7"; -> String str = "3" + "7"; -> String str = "37";

            +연산은 앞에서부터 순차적으로 수행합니다. 먼저 수행된 연산이 결합 연산인 경우 이후 모든 연산이 결합 연산됩니다.

            문자열을 기본(primitive) 타입으로 강제 타입 변환

            변환 타입                       사용 예
            String->byte        String str = "10"
                                byte value = Byte.parseByte(str);
            String->short       String str = "200"
                                short value = Short.parseShort(str);
            String->int         String str = "30000"
                                int value = Integer.parseInt(str);
            String->long        String str = "40000000000"
                                long value = Long.parseLong(str);
            String->float       String str = "12.345"
                                float value = Float.parseFloat(str);
            String->double      String str = "12.345"
                                double value = Double.parseDouble(str);
            String->boolean     String str = "true"
                                boolean value = Boolean.parseBoolean(str);
            숫자 외 요소를 포함하는 문자열을 숫자 타입 변환 시도할 경우 숫자 형식 예외가 발생합니다
            String str = "1a"
            int value = Integer.parseInt(str);  //NumberFormatException 발생
            반대로 String.valueOf()메서드를 사용하면 기본 타입을 문자열로 변환할 수 있습니다.
            String str = String.valueOf(기본 타입);
         */
    }

}
