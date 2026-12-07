public class OverLoadExercise {

	public static void main(String[] args) {
	
		Methods method = new Methods();
		System.out.println("最大值是" + method.max(200,100,200.1));
	}
}


class Methods{
	// public void m(int n1){
	// 	System.out.println("平方等于" + (n1*n1));
	// }
	// public void m(int n1, int n2){
	// 	System.out.println("乘积等于" + (n1 * n2));
	// }
 	// public void m(String n1){
 	// 	System.out.println("传入的结果是" + n1);
 	// }


 	public int max(int n1,int n2){
 		return n1 > n2 ? n1 : n2;
 	}
 	public double max(double n1,double n2){
 		return n1 > n2 ? n1 : n2;
 	}
 	public double max(double n1,double n2,double n3){
 		double max1 = n1 > n2 ? n1 : n2;
 		return max1 > n3 ? max1 : n3;
 	}

}