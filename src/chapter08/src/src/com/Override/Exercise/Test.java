package src.com.Override.Exercise;

public class Test {
    public static void main(String[] args){
        Person person = new Person("jack",21);
       System.out.println(person.say());
        Student student = new Student("Tony",39,122201,99.1);
        System.out.println(student.say());

    }
}
