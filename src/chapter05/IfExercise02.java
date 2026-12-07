public class IfExercise02 {

	public static void main(String[] args) {
		
	int i1 = 10;
	int i2 = 5;
	int i3 = i1 + i2;

	if((i3 % 3 == 0 )&& ( i3 %5 == 0 )){	

	System.out.println("能整除");
    }

    else{	//双分支在这里体现出来
    System.out.println("不能整除");
    }
	System.out.println("继续运行");	

}
}