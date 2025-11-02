package sec02.exam06;

public class ArrayReferenceObjectExample {
    static void main(String[] args) {
        String[] strArray = new String[3];
        strArray[0] = "Java";
        strArray[1] = "Java";
        strArray[2] = new String("Java");
        System.out.println(strArray[0]==strArray[1]); //객체가 같습니다.
        System.out.println(strArray[0]==strArray[2]); //객체가 다르고, 문자리터럴이 같습니다.
        System.out.println(strArray[0].equals(strArray[2])); //객체가 다르고, 문자리터럴이 같습니다.
    }
}
/*
배열 복사
배열을 복사할 때는 for문을 이용하거나 System.arraycopy()를 이용해서 복사할 수 있습니다.
System.arraycopy(Object src, int srcPos, Object dest, int destPos, int length);
String[] oldStrArray = { "java", "array", "copy" };
String[] newStrArray = new String[5];

System.arraycopy( oldStrArray, 0, newStrArray, 0, oldStrArray.length);
                //oldStrArray를 0번째부터 newStarArray로 0번째부터 .length의 길이만큼 복사합니다.

oldStrArray    복사       newStrArray
ㅁ    ㅁ    ㅁ         ->       ㅁ ㅁ ㅁ null null
↓     ↓     ↓                  ↓  ↓  ↓
"j"  "a"   "c"                "j" "a" "c"
                              좌측과 같은 주소
 */