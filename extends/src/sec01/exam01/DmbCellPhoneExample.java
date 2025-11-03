package sec01.exam01;

public class DmbCellPhoneExample {
    static void main(String[] args) {
        //DmbCellPhone 객체를 생성합니다.
        DmbCellPhone dmbCellPhone = new DmbCellPhone("자바몬", "검정",10);
        //CellPhone으로부터 상속 받은 멤버
        //필드
        System.out.println("모델: " + dmbCellPhone.model);
        System.out.println("색상: " + dmbCellPhone.color);

        //DmbCellPhone의 필드
        System.out.println("채널: " + dmbCellPhone.channel);

        //CellPhone으로부터 상속 받은 메서드 호출
        dmbCellPhone.powerOn();
        dmbCellPhone.bell();
        dmbCellPhone.sendVoice("여보세요.");
        dmbCellPhone.receiveVoice("안녕하세요. 저는 홍길동입니다.");
        dmbCellPhone.sendVoice("반갑습니다.");
        dmbCellPhone.hangUp();

        //DmbCellPhone의 메서드 호출
        dmbCellPhone.turnOnDmb();
        dmbCellPhone.changeChannelDmb(6);
        dmbCellPhone.turnOffDmb();

    }
}
/*
동시에 여러 개의 부모 클래스를 상속할 수 없습니다.
그리고 부모 클래스에서 private 접근 제한을 갖는 필드와 메서드는 상속대상에서 제외됩니다.
부모와 자식 클래스가 다른 패키지에 존재할 경우 default 접근 제한된 필드와 메서드 역시 제외됩니다.

부모 생성자 호출
자식 객체를 생성할 때 부모 객체가 먼저 생성되고 그 다음 자식 객체가 생성됩니다.
DmbCellPhone dmbCellPhone = new DmbCellPhone();
자식 생성자의 맨 첫 줄에서 부모 생성자가 호출됩니다.
public DmbCellPhone() {
    super();
}
public CellPhone() {
}                                                                       힙 영역
명시적으로 부모 생성자를 호출하려는 경우입니다.                              CellPhone객체
자식클래스 (매개변수선언, ...) {               스택 영역                       부모 객체
    super(매개값, ...);                dmbCellPhone                        ↑상속
    ...                                         객체 번지(주소)       DmbCellPhone객체
}                                                            ->          자식객체
                                   new연산자를 통해서 자식객체를 생성하면, 부모객체먼저 생성되고, 자식객체가 생성됩니다.







 */