public class VarScopeDetail {

	public static void main(String[] args) {

		// Person p =new Person();
		// p.say();
		T t1 = new T();
		t1.test();
		
	}
}

class T{
	public void test(){
		Person p1 = new Person();
		System.out.println(p1.name);
	}
}

class Person{

	String name = "Steve";

	public void say(){
		String name = "king";
		System.out.println("say() name=" + name);
	}
}