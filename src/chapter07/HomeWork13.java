public class HomeWork13 {

	public static void main(String[] args) {
					
			Circle c = new Circle();
			PassObject po= new PassObject();
			po.printAreas(c,5);

	
	}
}


class Circle{//类
	double radius;//半径
	public Circle(){
		
	}
	public Circle(double radius){
		this.radius = radius;
	}
	public double findArea(){
		return (this.radius * this.radius *Math.PI);
	}
	//添加方法setRadius，修改对象的半径值
	public void setRadius(double radius){
		this.radius = radius;
	}
}

class PassObject{
	public void printAreas(Circle c,int times){
		System.out.println("Radius" + "\tArea");
		for(int i = 1;i < times+1;i++){
			c.setRadius(i);
			System.out.println((double)i + "\t" + c.findArea());
		}
	}
}