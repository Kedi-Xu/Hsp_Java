public class OverLoadExercise {

	public static void main(String[] args) {
	
		M test = new M();
		System.out.println(test.m(10,2));
	}
}


class Methods{
	public void m(int n1){
		System.out.println("平方等于" + (n1*n1));
	}
	public void m(int n1, int n2){
		System.out.println("乘积等于" + (n1 * n2));
	}
 	public void m(string "n1"){
 		System.out.println("结果是" + "n1");
 	}

}