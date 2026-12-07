package src.com.extend.improve;

import com.extend.Graduate;
import com.extend.Pupil;

public class Extends01 {
    public static void main(String[] args){
        Pupil pupil = new Pupil();
        pupil.name = "小明";
        pupil.age = 12;
        pupil.testing();
        pupil.setScore(60);
        pupil.showInfo();
        System.out.println("=======");
        Graduate graduate = new Graduate();
        graduate.name = "小银";
        graduate.age = 20;
        graduate.testing();
        graduate.setScore(99);
        graduate.showInfo();
    }
}
