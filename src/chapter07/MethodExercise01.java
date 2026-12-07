public class MethodExercise01 {

	public static void main(String[] args) {


		AA a = new AA();
		// if(a.isOdd(2)){
		// 	System.out.println("是奇数");
		// }else{
		// 	System.out.println("是偶数");

		// }

		
		a.print(8,6,'*');


	}

}

// 编写类AA，有一个方法：判断一个数是奇数还是偶数，返回boolean
class AA{
	// 思路：1.方法的返回类型 boolean
	// 2.方法的名字 isOdd
	// 3.方法的形参 int num
	// 4.方法体 判断

		public boolean isOdd(int num){
			// if(num % 2 != 0){
			// 	return true;
			// }else{
			// 	return false;
			// }
			// 可以写成↓
			// return num % 2 != 0 ? true:false;
			//再升级
			return num % 2 != 0;


		}
	
	// 1.方法的返回类型 void
	// 2.方法的名字 print
	// 3.方法的形参 (int row,int col，char c)
	// 4.方法体 循环

		public void print(int row,int col,char c){
			for(int i = 0; i < row;i++){
				for(int j = 0; j < col;j++){//输出每一行
					System.out.print(c);
				}
				System.out.println();//换行

			}
		}

}
