public class MethodExercise001 {

	public static void main(String[] args) {



		AA a = new AA();

		// if(a.isOdd(101)){
		// 	System.out.println("是奇数");
		// }else{
		// 	System.out.println("是偶数");

		// }
		a.print(2,11,'$');

	}
}



class AA{
	// 方法的返回类型，名字，形参，方法体
	public boolean isOdd(int num){
		return num %2 != 0;
	}

	public void print(int row,int col,char c){
		for(int i =0;i < row;i++){
			for(int j = 0 ;j < col;j++){
				System.out.print(c);
			}
			System.out.println();
		}
	}



}