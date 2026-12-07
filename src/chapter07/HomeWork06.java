public class HomeWork06 {

	public static void main(String[] args) {
			
		Cale test1 = new Cale(11,2);
		Cale test2 = new Cale(2,0);

		System.out.println(test1.add());
		Double divRes = test2.divide();
		if(divRes != null){
		System.out.println("除" + divRes);
		}


	}
}

class Cale{
	double n1;
	double n2;
	public Cale(double n1,double n2){
		this.n1 = n1;
		this.n2 = n2;
	}
	public double add(){
		return this.n1 + this.n2;
	}
	public double subtract(){
		return this.n1 - this.n2;
	}
	public double multiply(){
		return this.n1 * this.n2;
	}
	public Double divide(){
		if(n2 != 0){
		return this.n1 / this.n2;
		}else{
			System.out.println("除数不能为0");
			return null;
		}
	}
}