package sec02.exam03;

public class ArrayCreateByNewExample {
    static void main(String[] args) {
        int[] arr1 = new int[3];
        //int배열의 초기값은 0입니다.
        for (int i = 0; i < 3;i++){
            System.out.println("arr1[" + i + "]: " + arr1[i]);
        }
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        //int배열에 값을 넣어 출력해줍니다.
        for (int i = 0; i < 3; i++){
            System.out.println("arr1[" + i + "]: " + arr1[i]);
        }
        double[] arr2 = new double[3];
        //double배열의 초기값은 0.0입니다.
        for(int i=0;i<3;i++){
            System.out.println("arr2[" + i + "]: " + arr2[i]);
        }
        arr2[0] = 0.1;
        arr2[1] = 0.2;
        arr2[2] = 0.3;
        //double배열에 값을 넣어 출력해줍니다.
        for(int i=0;i<3;i++){
            System.out.println("arr2[" + i + "]: " + arr2[i]);
        }
        String[] arr3 = new String[3];
        //String 배열의 초기값은 null입니다.
        for(int i = 0; i < 3; i++) {
            System.out.println("arr3[" + i + "]: " + arr3[i]);
        }
        arr3[0] = "1월";
        arr3[1] = "2월";
        arr3[2] = "3월";
        //String 배열에 값을 넣어 출력해줍니다.
        for(int i = 0; i < 3; i++){
            System.out.println("arr3[" + i + "]: " + arr3[i]);
        }

        char[] arr4 = new char[3];
        //char 배열의 초기값은 '\u0000'입니다.
        for(int i = 0; i < 3; i++) {
            System.out.println("arr4[" + i + "]: " + arr4[i]);
        }
        arr4[0] = 'a';
        arr4[1] = 'b';
        arr4[2] = 'c';
        for(int i = 0; i < 3; i++) {
            System.out.println("arr4[" + i + "]: " + arr4[i]);
        }

        long[] arr5 = new long[3];
        //long 배열의 초기값은 '0L'입니다.
        for(int i = 0; i < 3; i++) {
            System.out.println("arr5[" + i + "]: " + arr5[i]);
        }
        arr5[0] = 9223372036854775807L;
        arr5[1] = -9223372036854775808L;
        arr5[2] = 0L;
        for(int i = 0; i < 3; i++) {
            System.out.println("arr5[" + i + "]: " + arr5[i]);
        }

        boolean[] arr6 = new boolean[3];
        //boolean 배열의 초기값은 false입니다.
        for(int i = 0; i < 3; i++) {
            System.out.println("arr6[" + i + "]: " + arr6[i]);
        }

        //클래스와 인터페이스의 초기값은 null입니다.

        /*
        배열 생성 후 특정 인덱스 위치에 새 값을 저장합니다.
        int[] scores = new int[30];
        String[] names = new String[30];
        scores[0] = 93;
        scores[1] = 87;

        배열 길이
        배열의 길이는 배열에 저장할 수 있는 전체 항목의 개수를 의미합니다.
        배열 길이를 얻기 위해선 length필드를 읽으면 됩니다.
                                  뒤에 소괄호가 오지않음
        length를 활용하여 looping하면 편리합니다.
        int[] intArray = { 10, 20, 30};
        int num = intArray.length;
        length필드는 읽기 전용이기에 수정할 수 없습니다.
        intArray.length = 10; <-잘못된 코드



         */
    }
}
