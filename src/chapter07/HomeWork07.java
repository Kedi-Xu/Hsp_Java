public class HomeWork07 {

	public static void main(String[] args) {
			
		Dog d = new Dog("Jack","White",10);
		System.out.println(d.show());
	}
}



class Dog{
	String name;
	String color;
	int age;
	public Dog(String name,String color,int age){
		this.name = name;
		this.color = color;
		this.age = age;
	}

	public String show(){
		return "这条狗的名字是" + this.name + "，颜色是" + this.color + ",年龄是" + this.age;

	}
}
