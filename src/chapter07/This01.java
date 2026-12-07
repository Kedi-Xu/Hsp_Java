public class This01 {

	public static void main(String[] args) {
		
	Dog dog1 = new Dog("大壮",3);
	dog1.info();
	Dog dog2 = new Dog("大黄",2)；
	dog2.info();

	}
}


class Dog{//类
	String name;
	int age;

	// public Dog(String dName,int dAge){//构造器
	// 	name = dName;
	// 	age = dAge;
	// }

	public Dog(String name,int age){//构造器
		this.name = name;
		// 加了this 当前对象的属性
		this.age = age;
		//同理
	}

	public void info(){//成员方法
		System.out.println(name + "\t" + age + "\t");
	}
}