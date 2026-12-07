import java.util.Scanner;
import java.util.Random;
public class HomeWork14 {

	public static void main(String[] args) {
					

			Tom t = new Tom();
			int isWinCount = 0;

			int[][] arr1 = new int[3][3];
			int j = 0;

			String[] arr2 = new String[3];

			Scanner scanner = new Scanner(System.in);
			for(int i = 0;i < 3;i++){
			//获取玩家出拳
			System.out.println("请输入 0（石头） 1（剪刀） 2（布）" );
			int num = scanner.nextInt();
			t.setTomGuessNum(num);
			int tomGuess = t.getTomGuessNum();
			arr1[i][j + 1] = tomGuess;

			// 获取电脑出拳
			int comGuess = t.computer();
			arr1[i][j + 2] =comGuess;

			//比较玩家和电脑
			String isWin = t.vsComputer();
			if("你赢了".equals(isWin)){
				isWinCount++;
			}
			arr2[i] = isWin;
			arr1[i][j] = i +1;

			//对每一局的情况进行输出
			System.out.println("==========");
			System.out.println("局数\t玩家的出拳\t电脑的出拳\t输赢情况");
			System.out.println((i + 1) + "\t" + tomGuess + "\t\t" + comGuess +"\t\t" + isWin);
			System.out.println("==========");
			System.out.println("\n\n");
			}
			//对游戏最终的结果进行输出
			System.out.println("局数\t玩家的出拳\t电脑的出拳\t输赢情况");
				for(int a = 0; a < arr1.length; a++){
					for(int b = 0; b < arr1[a].length;b++){
						System.out.println(arr1[a][b] + "\t\t\t");
					}
					System.out.print(arr2[a]);
					System.out.println();
				}
				System.out.println("你赢了" + isWinCount + "次");
			
			

	
	}
}


class Tom{
	int tomGuessNum;//玩家出拳类型
	int comGuessNum;
	int winCountNum;
	int count =1;

	public int computer(){
		Random n = new Random();
		comGuessNum = n.nextInt(3);
		return comGuessNum;
	}

	
	public void setTomGuessNum(int tomGuessNum){
		if(tomGuessNum > 2 || tomGuessNum <0){
			System.out.println("数字输入错误");
		}
		this.tomGuessNum = tomGuessNum;
	}
	public int getTomGuessNum(){
		return tomGuessNum;
	}

	public String vsComputer(){
		if(tomGuessNum == 0 && comGuessNum == 1){
			return "你赢了";
		}else if(tomGuessNum == 1 && comGuessNum == 2){
			return "你赢了";
		}else if(tomGuessNum == 2 && comGuessNum == 0){
			return "你赢了";
		}else if(tomGuessNum == comGuessNum){
			return "平手";
		}else{
			return "你输了";
		}
	}

} 