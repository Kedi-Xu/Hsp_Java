package src.com.edu.static_.final_;

public class Final01 {
}




class A{

}

class B extends A{}

class C {
//    如果想让该方法不能被子类重写，用final修饰
    public void hi(){

    }
}

class D extends C{
    @Override
    public void hi() {
        super.hi();
    }
}

class E {
    public double TAX_RATE = 0.08;
}


