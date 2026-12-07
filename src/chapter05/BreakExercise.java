public class BreakExercise {

	public static void main(String[] args) {
		
		
			int sum = 0;//总数

			// 注意i的作用范围在for的大括号里
			// 可以定义一个n，把i再赋给它
			int i =0;
		    for(;i <= 100;){
		    	i ++;
		    	sum += i;
				if(sum > 20){
			        // System.out.println("和第一次>20，当前数是" + i);
					break ;
				}
			}
			System.out.println("当和第一次大于20，当前数是" + i);
	}
}