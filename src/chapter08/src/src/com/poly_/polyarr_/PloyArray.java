package src.com.poly_.polyarr_;

public class PloyArray {
    public static void main(String[] args) {
        Person[] persons = new Person[5];
        persons[0] = new Person("jack", 30);
        persons[1] = new Student("Jim", 18, 100);
        persons[2] = new Student("Smith", 18, 70);
        persons[3] = new Teacher("Scoot", 38, 20000);
        persons[4] = new Teacher("kate", 28, 22000);

//        遍历多态数组，调用say
        for (int i = 0; i < persons.length; i++) {
//          persons[i]编译类型是Person，运行类型是根据实际情况由JVM来判断
            System.out.println(persons[i].say());
            if (persons[i] instanceof Student) {//判断persons[i]的运行类型是不是Student
                Student student = (Student) persons[i];
                student.study();
//也可以写成一条：((Student)persons[i].study())
            } else if (persons[i] instanceof Teacher) {
                Teacher teacher = (Teacher) persons[i];
                teacher.teach();
            } else if (persons[i] instanceof Person) {

            } else {
                System.out.println("你的类型有误，请自己检查");
            }
        }
    }
}

