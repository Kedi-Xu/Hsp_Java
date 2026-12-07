public class HomeWork03 {

	public static void main(String[] args) {
			
		Book a = new Book("罗密欧与朱丽叶",150);		
		a.updatePrice();
		System.out.println(a.name + "的价格是" + a.price );
		
	}
}


class Book{
	String name;
	double price;
	public Book(String name,double price){
		this.name = name;
		this.price = price;
	}
	public void updatePrice(){
		if(this.price > 150){
			this.price = 150;
		}else if(this.price > 100){
			this.price = 100;
		}
		
	}

}