package chapter09.HomeWork.HomeWork10;

public class HomeWork10 {
    public static void main(String[] args){
        Doctor doctor = new Doctor("Strange",39,"Professor",'男',20000);
        Doctor doctor1 = new Doctor("Peter", 39, "Professor", '男', 20000);
        System.out.println(doctor.equals(doctor1));
    }
}
