package sec01.exam01.hankook;

public class Tire {
}
/*
패키지와 접근 제한자
패키지는 폴더 구조를 갖는다.
프로젝트 개발 시 클래스를 체계적으로 관리하기 위해 패키지를 사용합니다.
클래스와 클래스의 멤버를 사용 범위에 맞게
                        접근 제한자를 활용합니다.

패키지(Package): 패키지의 물리적인 형태는 파일 시스템의 폴더입니다.
패키지는 클래스의 일부분으로, 클래스를 유일하게 만들어주는
                                        식별자 역할을 합니다.
즉 클래스 이름이 동일하더라도 패키지가 다르면 다른 클래스로 인식합니다.
클래스의 전체 이름은 패키지+클래스를 사용해서 다음과 같이 표현합니다.
- 상위패키지.하위패키지.클래스
com.mycompany.A             상위패키지(com)
com.yourcompany.B                       -하위패키지(mycompany)-A.class
 도메                                    -하위패키지(yourcompany)-B.class

패키지 선언
패키지 선언은 클래스 작성 시 해당 클래스가 어떤 패키지에 속할 것인지를 선언하는 것입니다.
package 상위패키지.하위패키지;
public class ClassName {...}

                      package com.mycompany;
                      public class Car {...}
        com
            mycompany                       com
                    Car.class                   //yourcompany
                                                            Car.class
패키지 명명 규칙
-숫자로 시작 불가
-_ 및 $ 제외한 특수문자 사용 불가
-java로 시작하는 패키지는 자바 표준 API에서만 사용하므로 사용불가
-모두 소문자로 작성하는 것이 관례


클래스를 구분해서 가질 수 있게됩니다.
 */
