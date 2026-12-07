package src.com.edu.static_.interface_;

public class ExtendsVsInterface {
    public static void main(String[] args) {
        LittleMonkey 悟空 = new LittleMonkey("悟空");
        悟空.climbing();
        悟空.swimming();
        悟空.flying();
    }
}


class Monkey {
    private String name;

    public Monkey(String name) {
        this.name = name;
    }

    public void climbing() {
        System.out.println("猴子" + name + "会爬树");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

interface  Fishable{
    void swimming();
}
interface  Biradable{
    void flying();
}


class LittleMonkey extends Monkey implements Fishable,Biradable{
    public LittleMonkey(String name) {
        super(name);
    }

    @Override
    public void swimming() {
        System.out.println(getName()+ "通过学习，可以像鱼儿一样游泳");
    }

    @Override
    public void flying() {
        System.out.println(getName() + "通过学习，可以像鸟儿一样飞翔");
    }
}