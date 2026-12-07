package src.com.edu.static_.final_;

public class FinalExercise01 {
    public static void main(String[] args){
        Circle circle = new Circle(5.0);
        System.out.println(circle.getArea());
    }

}


class Circle{
    private double radius;
    private final double PI =3.14;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea(){
        return radius *radius * PI;
    }

}

class Circle2{
    private double radius;
    private final double PI;

    public Circle2(){
        PI = 3.14;
    }


    public double getArea(){
        return radius *radius * PI;
    }
}


class Circle3{
    private double radius;
    private final double PI;
    {
        PI = 3.14;
    }


    public double getArea(){
        return radius *radius * PI;
    }
}