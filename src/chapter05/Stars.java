public class Stars {

	public static void main(String[] args) {
		/*思路分析：1.化繁为简 先打印一个矩形
		2.打印半个金字塔
		3.打印整个金字塔
		4.打印空心金字塔

		*/

		for(int i = 1; i <= 5; i++){//i表示层数
			for(int k =1; k <= 5 - i;k++){//输出的是每层前面空格数
			   System.out.print(" ");
			}

			//控制打印每层星星的个数
			for(int j = 1; j <= 2*i-1 ; j++){
			System.out.print("*");
			}
			// 每打完一层的*，就换行
			System.out.println("");//换行
   		}	
	}
}