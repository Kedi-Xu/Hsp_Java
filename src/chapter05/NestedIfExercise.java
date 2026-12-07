import java.util.Scanner;
public class NestedIfExercise {

	public static void main(String[] args) {
	Scanner myScanner = new Scanner(System.in);

	System.out.println("请输入月份");
    int month = myScanner.nextInt();

    if(month >= 4 && month <=10 ){

    System.out.println("请输入年龄");
    int age = myScanner.nextInt();

    if(age>=18 && age<=60 ){	
		System.out.println("成人票价：60");
    }

    else if( age <=18 ){	
    	System.out.println("儿童半价");
    }	

	else if( age >60 ){	
    	System.out.println("老人1/3");
    }	

}

 else {
 	System.out.println("请输入年龄");
    int age2 = myScanner.nextInt();

 	if(age2>=18 && age2<=60 ){		
 	System.out.println("成人票价：40");
 }

 	else{
	System.out.println("其他：20");
 	}

 }
 }
 }