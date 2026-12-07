public class VarParameter01 {

	public static void main(String[] args) {
	
		HspMethod m =new HspMethod();
		System.out.println(m.sum(2,5,100));


	}
}


class HspMethod{
	// 1.int...表是接受的是可变参数，类型是int，即可以接收多个int(0-多)
	// 2.使用可变参数时，可以当做数组来使用，即nums 可以当做数组
	public int sum(int... nums){
		System.out.println("接受的参数个数"+ nums.length);
		int res = 0;
		for(int i = 0; i < nums.length;i++){
			res += nums[i];
		}
		return res;
	}

}