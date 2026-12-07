package src.com.extend;

public class Extends01 {
    public static void main(String[]args){
        Pupil pupil = new Pupil();
        pupil.name = "小明";
        pupil.age = 10;
        pupil.testing();
        pupil.setScore(60);
        pupil.showInfo();
        System.out.println("=======");
        Graduate graduate = new Graduate();
        graduate.name = "小金";
        graduate.age = 19;
        graduate.testing();
        graduate.setScore(90);
        graduate.showInfo();
    }
}
