package sec01.exam01;

public class DmbCellPhone extends CellPhone{
    //model, color, powerOn(), powerOff(), .. 등을 상속받아 가집니다.
    // 필드
    int channel;
    DmbCellPhone(String model, String Color, int channel) {
        this.model = model;
        this.color = Color;
        this.channel = channel;
    }
    //메서드
    void turnOnDmb() {
        System.out.println("채널" + channel + "번 DMB 방송 수신을 시작합니다.");
    }
    void changeChannelDmb(int channel) {
        this.channel = channel;
        System.out.println("채널" + channel + "번으로 바꿉니다.");
    }
    void turnOffDmb() {
        System.out.println("DMB 방송 수신을 멈춥니다.");
    }
}
