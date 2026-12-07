
import java.util.Scanner;
public class If02 {

	public static void main(String[] args) {
		
	Scanner myScanner = new Scanner(System.in);
	System.out.println("请输入年龄");
    int age = myScanner.nextInt();
	
	if(age > 18 ){	

	System.out.println("你已满18岁，要对自己的行为负责");
    }

    else{	//双分支在这里体现出来
    System.out.println("你未满18岁，放过你了");
    
}
}