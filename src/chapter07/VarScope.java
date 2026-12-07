public class VarScope {

	public static void main(String[] args) {

		
	}
}


class Cat{
	// 全局变量：也就是属性，作用域为整个类体 Cat类：cry eat等方法使用属性
	// 属性在定义时，可以直接赋值
	int age = 10;//指定的值是10

	public void cry(){
		// 1.局部变量一般是指在成员方法中定义的变量
		// 2.n 和 name就是局部变量
		// 3.n 和 name 的作用域在cry方法中
		int n =10;
		String name = "jack";
		System.out.println("在cry中使用属性 age=" + age);
	}

	public void eat(){
		System.out.println("在eat中使用属性 age=" + age);
	}



}