import java.util.Scanner;
public class ArrayReduce {

	public static void main(String[] args) {
	Scanner myScanner = new Scanner(System.in);
//1.
	int[] arr = {1,2,3,4,5};
	          System.out.println("===arr目前元素情况===");
				for(int i = 0;i < arr.length;i++){
					System.out.println(arr[i]);
				}

    	do{
	    		int[] arrNew = new int[arr.length -1];
	          if(arr.length == 1){
				System.out.println("不能再缩减");
	          	break;
	          }

				System.out.println("是否进行缩减？Y/N");
				char key = myScanner.next().charAt(0);
		          if(key == 'N'){//输入n就退出
				    System.out.println("退出程序");
		        	break;
		          }
				for(int i = 0; i <arrNew.length;i++){
					arrNew[i] = arr[i];
				}
				arr = arrNew;
				System.out.println("===arr缩减后的元素情况===");
				for(int i = 0;i < arr.length;i++){
					System.out.println(arr[i]);
				}
			    

    	}while(true);

            
		
	}	
	
}
