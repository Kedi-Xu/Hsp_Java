public class ForExercise {
// 1.编程思想：化繁为简-把复杂的需求，拆解成简单的需求
// 2.先死后活：先考虑固定的值，然后转换成可以灵活变化的值
//本题做了优化，都做成了变量
	
	public static void main(String[] args) {

	 int sum = 0;//算总和
	 int count = 0;//统计9倍数的个数
	 int start = 10;
	 int end = 220;
	 int t = 5;
  	 for(int i = start; i <= end ; i++){
  	 	if(i % t == 0){
    	 System.out.println("i=" + i);
		 count++;
		 sum += i;// sum = sum +1
    	 
  	 	} 	
	}
	System.out.println("count=" + count);
	System.out.println("sum=" + sum);
    	
	}
}	