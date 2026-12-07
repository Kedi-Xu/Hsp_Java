package chapter09.HomeWork.Homework2;

public class Instructor extends Teacher {
    public Instructor() {
    }

    public Instructor(String name, int age, String post, double salary, double grade) {
        super(name, age, post, salary, grade);
    }

    @Override
    public void introduce() {
        System.out.println("这是讲师的信息");
        super.introduce();
    }
}
