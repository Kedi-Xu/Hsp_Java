public class HomeWork12 {

	public static void main(String[] args) {
					
		Employee e1 = new Employee("Jack",'男',28,"工程师",15000);
		System.out.println(e1.name);
		Employee e2 = new Employee("Tony",'男',38);
		System.out.println(e2.name + e2.gender);
		Employee e3 = new Employee("会计",25000);
		System.out.println(e3.sal + e3.job);
		
		
	
	}
}


class Employee{
	String name;
	char gender;
	int age;
	String job;
	double sal;

	public Employee(String job,double sal){
	this.job = job;
	this.sal = sal;
	}
	public Employee(String name,char gender,int age){
	this.name = name;
	this.gender = gender;
	this.age = age;
	}
	public Employee(String name,char gender,int age,String job,double sal){
	this(name,gender,age);//使用了前面的构造器
	this.job = job;
	this.sal = sal;
	}

}