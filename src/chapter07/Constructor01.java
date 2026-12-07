public class Constructor01 {

	public static void main(String[] args) {
		// 当我们new一个对象时，直接通过构造器指定名字和年龄
		Person p1 =new Person("Smith",80);
		System.out.println("p1对象name= " + p1.name + "，年龄=" +p1.age);
	}
}



class Person{
	String name;
	int age;
	// 1.构造器没有返回值，也不能写void
	// 2.构造器的名称和类person必须一样
	// 3.(String pName,int pAge)是构造器形参列表，规则和成员方法一样
	public Person(String pName,int pAge){
		System.out.println("构造器被调用,完成对象的初始化");
		name = pName;
		age = pAge;
	}
}