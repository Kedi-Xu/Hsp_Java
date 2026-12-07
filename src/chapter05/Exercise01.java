public class Exercise01 {

	public static void main(String[] args) {

	/* 1.每次经过路口，减少5%
	2.分类两种情况，分别减少，算两种情况总数

*/

			 int money = 100000;
			 int count = 0;
			    while(true){
			    	 if(money > 50000){
			       money *= 0.95;
			       count++;
			       }else if(money >=1000){
			       
			    	 money -=1000;
			       count++;

			       }else{
			       	break;
			       }

			    } 
			       System.out.println("这个人可以经过" + count + "次路口");
	}
}	