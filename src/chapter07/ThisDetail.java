public class ThisDetail {

	public static void main(String[] args) {
	// T t1 = new T();
	// t1.f2();	
	
	T t2 = new T();

	}
}


class T{

	// 细节：构造器
	public T(){
		this("jack",100);//此时必须放在第一条语句
		System.out.println("T()构造器");
		// 在这里去访问T(String name, int age)构造器
	}
	public T(String name, int age){
		System.out.println("T(String name, int age)构造器");
	}

	//细节：访问成员方法的语法：
	public void f1(){
		System.out.println("f1()方法");
	}
	public void f2(){
		System.out.println("f2()方法");
		//调用本类的f1
		// 第一种方法
		f1();
		this.f1();
	}



}