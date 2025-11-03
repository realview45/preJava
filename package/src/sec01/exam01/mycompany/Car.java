package sec01.exam01.mycompany;

import sec01.exam01.hankook.SnowTire;
import sec01.exam01.hyundai.Engine;
import sec01.exam01.kumho.BigWidthTire;
//패키지 클래스 구조와 패키지 식별 예제입니다.
public class Car {
    //필드
    Engine engine = new Engine();
    SnowTire tire1 = new SnowTire();
    BigWidthTire tire2 = new BigWidthTire();

    //hankook.Tire와 kumho.Tire의 구분방법
    sec01.exam01.hankook.Tire tire3 = new sec01.exam01.hankook.Tire();
    sec01.exam01.kumho.Tire tire4 = new sec01.exam01.kumho.Tire();

}
/*
import문
사용하고자 하는 클래스 또는 인터페이스가 다른 패키지에 소속된 경우에는 해당 패키지클래스 또는 인터페이스를 가져와
사용할 것임을 컴파일러에 통지해야 합니다. 이때 import문을 사용합니다.
import 상위패키지.하위패키지.클래스이름;
import 상위패키지.하위패키지.*;

package com.mycompany;
import com.hankook.Tire;
[ 또는 import com.hankook.*; ]
public class Car {      애스터리스크(별표)
    Tire tire = new Tire();
}
패키지 선언과 클래스 선언 사이에 작성합니다. 하위 패키지는 별도로 import를 해야합니다.
import com.hankook.*;
import com.hankook.project.*;
다른 패키지에 동일한 이름의 클래스가 있을 경우에는 import와 상관없이 클래스 전체이름을 기술합니다.
*/
/*
접근 제한자(access modifier)
접근 제한자는 클래스와 인터페이스 및 이들이 가진 멤버의 접근제한을 하는데 사용합니다.
-public 접근제한자: 외부 클래스가 자유롭게 사용할 수 있도록 합니다.
-protected 접근제한자: 같은 패키지 또는 자식 클래스에서 사용할 수 있도록 합니다.
                    default 접근제한자와 유사하나 자식 클래스에서 사용가능하다는 점에서 조금 더 넓은 범위를 갖습니다.
-private 접근제한자: 외부에서 사용할 수 없도록 합니다.
    (싱글톤을 다룰 때, 생성자에 private -> 외부에서 해당 클래스의 생성자를 사용불가(객체를 만들수없다.))
-default 접근제한자: 같은 패키지에 소속된 클래스에서만 사용할 수 있도록 합니다.

public > protected > default > private 접근제한강화

클래스의 접근 제한
클래스 접근 제한은 같은 패키지 내에서만 사용할 것인지 다른 패키지 내에서도 사용할 수 있도록 할 것인지 결정하는 것을 말합니다.
package1                        package2                      package1                    package2
class A{}                       class C {               public class A {}          class C {
클래스앞에 아무것도 붙지 않았을 때는
default를 기본으로 갖고 있습니다.                           class B {                  }

class B{                        }                       }

}
A는 같은 패키지 내의 B에서는 사용가능하지만                    public 접근제한자를 가지므로 A는 B와 C모두에서 사용이 가능합니다.
    다른 패키지인 C에서는 사용할 수 없습니다.
 */