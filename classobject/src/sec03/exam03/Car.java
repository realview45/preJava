package sec03.exam03;
//다른 생성자 호출 예제
public class Car {
    String company = "현대자동차";
    String model;
    String color;
    int maxSpeed;
    //생성자
    public Car() {

    }

    public Car(String model) {
        this(model, null, 0);//다른 생성자를 호출하여 오버로딩 생성자의 중복을 방지합니다.
    }

    public Car(String model, String color) {
        this(model, color, 0);
    }

    public Car(String model, String color, int maxSpeed) {
        this.model = model;
        this.color = color;
        this.maxSpeed = maxSpeed;
    }
}
