public class ConstructorExercise {

	public static void main(String[] args) {
		
	Person p1 = new Person();//无参构造器
	System.out.println("p1的信息 name=" + p1.name + ",age= " + p1.age);
	Person p2 = new Person("Steve",30);
	System.out.println("p2的信息 name=" + p2.name + ",age= " + p2.age);

	}
}


class Person{
	String name;
	int age;
	public Person(){
		age = 18;
	}

	public Person(String pName, int pAge){
		name = pName;
		age = pAge;
	}
}