public class HomeWork05 {

	public static void main(String[] args) {
			

		Circle c = new Circle(10);

		System.out.println("半径为"+ c.radius +"的圆的周长是" +
			c.getCircumference() +",面积是" + c.getArea()
	);

		}
}

class Circle{
	double radius;

	public Circle(double radius){
		this.radius = radius;
	}
	public double getCircumference(){
		return (2*this.radius*Math.PI);
	}
	public double getArea(){
		return (this.radius*this.radius*Math.PI);
	}
}