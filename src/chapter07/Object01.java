
public class Object01 {

	public static void main(String[] args) {
// 使用面向对象的方式来解决养猫问题
// 1.定义一个，猫类

		// 使用OOP面向对象解决，创建一只猫对象
		// 1.new Cat()创建一只猫
		// 2.Cat cat1 = new Cat();把创建的猫赋给 cat1
		// 3.cat1就是一个对象
		Cat cat1 = new Cat();
		cat1.name = "小白";
		cat1.age = 3;
		cat1.color = "白色";
	    //创建第二只猫，赋给cat2
	    //cat2也是一个对象 
		Cat cat2 = new Cat();
		cat2.name = "小花";
		cat2.age = 100;
		cat2.color = "花色";

		// 怎么访问对象的属性
		System.out.println("第一只猫信息"+ cat1.name + " " 
	                    +cat1.age + " " + cat1.color);
		System.out.println("\n第二只猫信息"+ cat2.name + " " 
	                    +cat2.age + " " + cat2.color);

	}
}

class Cat{
			// 属性/成员变量
			String name;
			int age;
			String color;
		}