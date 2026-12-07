import java.util.Scanner;
public class SwitchExercise02 {

	public static void main(String[] args) {
	
	Scanner myScanner = new Scanner(System.in);
	System.out.println("请输入你的成绩");
	int score = myScanner.nextInt();

	if( score >= 0 && score <= 100){
	int i1 = score/60;


	switch(i1){// switch((int)(score / 60))
		case 1 :
			System.out.println("合格");
			break;
		case 0 :
			System.out.println("不合格");
			break;
	
	}
}
	else {
		System.out.println("输入的成绩要在0-100");

	}
	
	}
}