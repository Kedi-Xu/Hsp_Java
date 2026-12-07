import java.util.Scanner;
public class BreakExercise02 {

	public static void main(String[] args) {
	Scanner myScanner = new Scanner(System.in);	
		
		String password = "";
		String name = "";
		int chance = 3;//记录还有几次登录机会
			

		for(int i = 1;i <= 3;i++){
			System.out.println("请输入用户名");
		    name = 	myScanner.next();
			System.out.println("请输入密码");
		    password = myScanner.next();	
			//比较字符串的使用方法
			if("吴磊".equals(name) && "666".equals(password)){
			System.out.println("恭喜你，登陆成功");
				break;
			}
			chance--;
			System.out.println("你还有"+ chance +"次登录机会");

		}

			
	}
}