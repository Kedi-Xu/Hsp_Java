public class HomeWork02 {

	public static void main(String[] args) {
			
		A02 a = new A02();
		String[]arr = {"jack","thor","tony"};
		int index = a.find(arr,"steve");
		System.out.println("索引位置" + index);
		
	}
}


class A02{
	public int find(String[]arr, String target){
		if(arr == null || arr.length == 0){
			return -1;
		}
		for(int i = 0;i <arr.length;i++){
			if(target.equals(arr[i])){
				return i;
			}
		}
		return -1;
		}
}