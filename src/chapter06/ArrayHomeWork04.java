import java.util.Scanner;
public class ArrayHomeWork04 {

	public static void main(String[] args) {
 	int[]arr = {10,12,45,90};

 	Scanner input = new Scanner(System.in);

 	System.out.print("请输入要插入的数字");
 	int num = input.nextInt();

 	int[] newArr = new int[arr.length +1];

 	int index = arr.length;

 		for(int i = 0;i < arr.length;i++){
 				if(num < arr[i]){
 					index = i;
 					break;
 				}
		 }

		 for(int i = arr.length -1; i >= index;i--){
		 	newArr[i + 1] = arr[i];
		 }
		 newArr[index] = num;

		 for(int i = 0; i < index;i++){
		 	newArr[i] = arr[i];
		 }

		 	System.out.println("插入后的数组：");
		 	for(int i = 0; i <newArr.length;i++){
		 		System.out.print(newArr[i] + " ");
		 	}
		


	}
}