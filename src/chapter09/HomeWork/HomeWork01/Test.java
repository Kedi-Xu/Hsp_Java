package chapter09.HomeWork.HomeWork01;

public class Test {
    public static void main(String[] args) {
        Person p1 = new Person("Peter", 27, "Student");
        Person p2 = new Person("Strange", 29, "Doctor");
        Person p3 = new Person("Steve", 25, "Solider");

        Person[] persons = new Person[3];
        persons[0] = p1;
        persons[1] = p2;
        persons[2] = p3;

        for(int i = 0 ; i < persons.length -1 ; i++){//一共比几轮
            for(int j = 0; j<persons.length - 1- i;j++){//每一轮比较的次数
                if(persons[j].getAge() < persons[j + 1].getAge()) {
                    Person temp = persons[j];
                    persons[j] = persons[j + 1];
                    persons[j + 1] = temp;
                }
            }
        }
        for(int i = 0; i <persons.length;i++){
            System.out.println(persons[i].toString());
        }

    }
}
