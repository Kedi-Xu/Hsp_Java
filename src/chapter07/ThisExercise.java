public class ThisExercise {

	public static void main(String[] args) {
		
		Person p1 = new Person("Mary",20);
		Person p2 = new Person("Mary",20);
		
		System.out.println(p1.compareTo(p2));
	}
}


class Person{
	String name;
	int age;

	public Person(String name,int age){
		this.name = name;
		this.age = age;
	}

	public boolean compareTo(Person p){
		// if(this.name.equals(p.name) && this.age.equals == p.age){
		// 	return true;
		// }else{
		// 	return false;
		// }
		// 简化版↓
		return this.name.equals(p.name) && this.age == p.age;
	}
}