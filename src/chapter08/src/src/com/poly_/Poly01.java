package src.com.poly_;

import com.poly_.objectpoly.Rice;

public class Poly01 {
    public static void main(String[] args){
        Master master = new Master("Tom");
        Dog dog = new Dog("大黄--");
        Cat cat = new Cat("Jude--");
        Fish fish = new Fish("鲫鱼--");
        Bone bone = new Bone("排骨--");
        Pig pig = new Pig("Jerry");
        Rice rice = new Rice("大米饭");
        master.feed(dog,bone);
        System.out.println("=========");
        master.feed(cat,fish);
        System.out.println("=========");
        master.feed(pig,rice);

    }
}
