
public class ArrayHomeWork05 {

	public static void main(String[] args) {

		
		
 		int arr[] = new int[10];
		int temp = 0;//用于辅助交换的变量
		double sum = 0;
		
		int max = arr[0];
		int maxIndex = 0;

 		for(int i = 0;i < arr.length;i++){
 			arr[i] = (int)(Math.random() * 100) + 1;
 			sum +=arr[i];
		}

		System.out.print("===arr的元素情况===\n");
		for(int i =0; i < arr.length;i++){
			System.out.print(arr[i] + "\t");
		}	

        System.out.print("\n===arr的元素情况（倒序）===\n");
        for(int i = arr.length -1; i >= 0;i--){
			System.out.print(arr[i] + "\t");
        }
        System.out.print("\n平均值是\n"+ sum/10);

        for(int i = 0; i < arr.length; i++){
        	if( max < arr[i]){//说明max不是最大值，就变化
        		max = arr[i];
        		maxIndex = i;
        	}
        }
        System.out.println("\nmax="+ max + "\tmaxIndex="+ maxIndex);

        //检查数组中是否有8
        int findNum = 8;
        int index = -1;//如果找到，就把下标记录到Index
        for(int i = 0; i <arr.length; i++){
        	if(findNum == arr[i]){
        		System.out.println("找到数" + findNum + "下标=" +i);
        		index = i;
        		break;
        	}
        }
        if(index == -1){
        	System.out.println("没有找到数" + findNum);
        }

	}
}