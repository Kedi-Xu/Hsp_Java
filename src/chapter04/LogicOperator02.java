public class LogicOperator02{


	public static void main(String[] args) {

		//||短路或 和 |逻辑或 案例展示 
   		// int age = 50;
   		// if(age > 20 || age < 30 ){
			// System.out.println("Ok300");


   		// int age = 50;
   		// if(age > 20 | age < 30 ){
			// System.out.println("ok300");
   		int a = 4;
   		int b = 9;
   		//对于&&短路与而言，如果第一个条件为false，后面的不再判断
		//对&逻辑与而言，如果第一个条件为false，后面仍然会判断
		if(a > 1 || ++b > 4 ){
			System.out.println("Ok300");
		}
			System.out.println("a=" + a + "b=" + b);
// 会输出 ok300，但是++b无法执行，已经短路了
			if(a > 1 | ++b > 4 ){
			System.out.println("Ok300");
		}
			System.out.println("a=" + a + "b=" + b);
// 会输出 ok300，且++b也执行了
			
}
}

