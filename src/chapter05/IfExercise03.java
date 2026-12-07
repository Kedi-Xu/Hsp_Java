public class IfExercise03 {

	public static void main(String[] args) {
		
	int year = 2021;

	if((year % 4 == 0 && year %100 != 0 )|| (year % 400 == 0 )){	

	System.out.println(year + "是闰年");
    }

    else{	//双分支在这里体现出来
    System.out.println(year + "不是闰年");
    }
	System.out.println("继续运行");	

}
}