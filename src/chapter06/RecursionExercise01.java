public class RecursionExercise01 {

	public static void main(String[] args) {

		// T t1 = new T();
		// int n = 7;
		// int res = t1.fibonacci(n);
		// if(res != -1){
		// System.out.println("当n=" + n +",对应的斐波那契数=" +res);
		// }
		T t2 = new T();
		int day =14;
		int peachNum = t2.peach(day);
		if(peachNum != -1){
		System.out.println("第"+ day +"天有" + peachNum + "个桃子");
		}
	}
}	



class T{
	// 斐波那契数列需求分析
	// 1.当n=1，斐波那契数是1
	//2.当n=2，斐波那契数是2
	// 3.当n>=3，斐波那契数是前两个数的和
	public int fibonacci(int n){
		if(n >= 1){
			if( n==1 || n == 2){
				return 1;
			}else{
				return fibonacci(n-1) + fibonacci(n-2);
			}
		}
		else{
			System.out.println("要求输入的n>=1的整数");
			return -1;
		}  
	}

	//猴子吃桃问题：逆推法
	// 1.day =10，有一个桃,第九天有(day10+1)*2
	public int peach(int day){
		if(day == 10){//第十天只有一个桃
			return 1;
		}else if(day >= 1 && day <10){
			return (peach(day +1) +1) *2;
		}else{
			System.out.println("day必须在1-10");
			return -1;
		}
	}


}	