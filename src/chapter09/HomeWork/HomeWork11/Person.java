package chapter09.HomeWork.HomeWork11;

public class Person {
    public void run(){
        System.out.println("person run");

    }
    public void eat(){
        System.out.println("person eat");
    }
}

class Student extends Person{
    public void run(){
        System.out.println("student run");

    }
    public void study(){
        System.out.println("student study");
    }
}
