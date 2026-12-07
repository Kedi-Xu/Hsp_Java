package chapter09.HomeWork.Homework2;

public class HomeWork02 {
    public static void main(String[] args){
        Professor professor = new Professor("Dr.Strange", 39, "教授",30000,1.3);
        professor.introduce();
        ViceProfessor viceProfessor = new ViceProfessor("Tony", 32, "副教授", 20000, 1.2);
        viceProfessor.introduce();
        Instructor instructor = new Instructor("Peter", 21, "讲师", 10000, 1.1);
        instructor.introduce();
    }
}
