import java.util.Scanner;
public class ArrayAdd {

	public static void main(String[] args) {
	Scanner myScanner = new Scanner(System.in);

		int[]arr = {1,2,3};
    while(true){
		System.out.println("请添加一个数");
		int num = myScanner.nextInt();
		int[]arrNew = new int[arr.length+1]; 
		for(int i = 0; i < arr.length;i++){
		arrNew[i] = arr[i];
		}
		arrNew[arrNew.length - 1] = num;
		arr = arrNew;
		
		System.out.println("===新的数组是===");
		for(int i = 0; i < arr.length;i++){
		System.out.println(arr[i]);
		}
		System.out.println("添加成功，是否继续？Y/N");

		char answer = myScanner.next().charAt(0);
		if(answer == 'N'){
			break;
		}
	}	
	
	}
}