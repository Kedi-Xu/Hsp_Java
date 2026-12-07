
public class LogicOperator {

	public static void main(String[] args) {

		// && 和 & 使用
		int age = 50;
		if(age > 20 && age < 90 ){
		System.out.println("Ok100");
	}
	
   		int age2 = 50;
		if(age2 > 20 & age2 < 90 ){
		System.out.println("Ok100");

		//区别		
   		int a = 4;
   		int b = 9;
   		//对于&&短路与而言，如果第一个条件为false，后面的不再判断
		//对&逻辑与而言，如果第一个条件为false，后面仍然会判断
		if(a < 1 && ++b < 50 ){
			System.out.println("Ok300");
		}
			System.out.println("a=" + a + "b=" + b);



	}
}
}