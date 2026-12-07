public class StarsExercise {

	public static void main(String[] args) {
		/*思路分析：1.化繁为简 先打印一个10层矩形
		2.打印半个金字塔
		3.打印整个金字塔
		4.打印空心金字塔
		5.2.先死后活  把所有数做成变量
*/
		for(int i = 1; i <= 9; i++){//i表示层数

			if(i <= 5){


            for(int k = 1; k <= 5 - i; k++){//k表示每层前面空格数
			    System.out.print(" ");
			    }

			for(int j = 1; j <= 2*i-1;j++){
				if(j == 1 || j == 2*i -1){
			    System.out.print("*");
				}else{
					System.out.print(" ");
				}
			    }
            }else{

			// 下五层发生
            for(int k = 1; k <= i - 5; k++){//k表示每层前面空格数
			    System.out.print(" ");
			    }
			for(int j = 1; j <= 2*(10-i) -1;j++){
				if(j == 1 || j == 2*(10-i) -1){
			    System.out.print("*");
				}else{
					System.out.print(" ");
				}
			}
		    }

			System.out.println(" ");
		}
	}
}			