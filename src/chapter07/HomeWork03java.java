public class HomeWork03 {

	public static void main(String[] args) {
			
		Book a = new Book();
		System.out.println("书的价格是" + a.updatePrice(200) );
		
	}
}


class Book{
	public double updatePrice(double n){
		if(n > 150){
			return 150;
		}else if(n > 100){
			return 100;
		}
		return n;
		
	}
}