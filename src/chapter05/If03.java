
import java.util.Scanner;
public class If03 {

	public static void main(String[] args) {
		
	Scanner myScanner = new Scanner(System.in);
	System.out.println("请输入芝麻信用分");
    int score = myScanner.nextInt();

	//先对输入数据进行范围显示
    if(score >= 1 && score <=100 ){	


	if(score == 100 ){	

	System.out.println("信用极好");
    }

    	else if(80 < score && score <= 99){	
    System.out.println("信用优秀");
    }

    	else if(60 <= score && score< 80){	
    System.out.println("信用一般");
    }

   		else {	
    System.out.println("信用不及格");
    }

}
     else{
    System.out.println("信用分需要在1-100，请重新输入");
}

	
}
}