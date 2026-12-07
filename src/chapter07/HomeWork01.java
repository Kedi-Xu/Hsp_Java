public class HomeWork01 {

	public static void main(String[] args) {
			
		A01 a = new A01();
		double[]arr = {1};
		Double res = a.max(arr);
		if(res != null){
			System.out.println("arr最大的值是" + a.max(arr));
		}else{
			System.out.println("arr输入有误，数组不能为null或者{}");
		}
		
	}
}


class A01{
	public Double max(double[]arr){
		// 判断arr不是空
		//保证arr至少有一个元素
		if(arr != null && arr.length > 0){

		double maxNum = arr[0];
		for(int i = 0;i <arr.length;i++){
			if(arr[0] < arr[i]){
				maxNum = arr[i];
			}
		}
		return maxNum;
		}else{
			return null;
		}

	}
}说