package chapter09.HomeWork.HomeWork13;

public class HomeWork13 {
    public static void main(String[] args) {

//        Teacher teacher = new Teacher("张飞", 30, '男', 5);
//        teacher.printInfo();
//        System.out.println("--------------------------");
//        Student student = new Student("小明", 15, '男', "00023102");
//        student.printInfo();


        Person[] persons = new Person[4];
        persons[0] = new Student("Peter", 15, '男', "90001");
        persons[1] = new Student("Wanda", 19, '女', "90002");
        persons[2] = new Teacher("Tony", 39, '男', 19);
        persons[3] = new Teacher("Natasha", 32, '女', 6);

        //创建对象
        HomeWork13 homework13 = new HomeWork13();
        homework13.bubbleSort(persons);
        //输出排序后的数组
        System.out.println("------排序后的数组------");
        for (int i = 0; i < persons.length; i++) {
            System.out.println(persons[i].toString());
        }
//遍历数组，调用底下的test方法
        System.out.println("============");
        for(int i = 0; i <persons.length;i++){//遍历多态数组，遍历一个就传一个给test方法
            homework13.test(persons[i]);
        }

    }

    public void test(Person p) {
        if (p instanceof Student) {//p运行类型如果是Student
            ((Student)p).study();
        }else if(p instanceof Teacher){
            ((Teacher)p).teach();
        }else{
System.out.println("Do nothing……");
        }
    }


    public void bubbleSort(Person[] persons) {

        for (int i = 0; i < persons.length - 1; i++) {
            for (int j = 0; j < persons.length - i - 1; j++) {
                if (persons[j].getAge() > persons[j + 1].getAge()) {

                    Person temp = persons[j];
                    persons[j] = persons[j + 1];
                    persons[j + 1] = temp;
                }
            }
        }
    }
//

}

