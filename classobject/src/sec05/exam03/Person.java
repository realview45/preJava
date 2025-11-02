package sec05.exam03;

public class Person {
    //final은 초기화를 즉시 해주거나
    final String nation = "Korea";
    //생성자 안에서 값을 초기화를 해주어야 합니다.
    final String ssn;
    String name;
    public Person(String ssn, String name){
        this.ssn =ssn;
        this.name = name;
    }
}
