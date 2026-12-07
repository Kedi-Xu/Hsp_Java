public class ConstructorDetail {

	public static void main(String[] args) {
		
		Person p1 = new Person("Steve",30);//第一个构造器
		Person p2 = new Person("Natasha");//第二个构造器

		Dog dog1 = new Dog();
	}
}

class Dog{
	//如果程序员没有定义构造器，系统会自动给类生成一个默认无参构造器
	/*
	Dog(){}
	*/

	public Dog(String dName){
	}
	Dog(){
		
	}
}

class Person{
	String name;
	int age;
	public Person(String pName, int pAge){
		name = pName;
		age = pAge;
	}

	public Person(String pName){
		name = pName;
	}
}