package chapter09.HomeWork.Homework2;

public class ViceProfessor extends Teacher {
    public ViceProfessor() {
    }

    public ViceProfessor(String name, int age, String post, double salary, double grade) {
        super(name, age, post, salary, grade);
    }

    @Override
    public void introduce() {
        System.out.println("这是副教授的信息");
        super.introduce();
    }
}
