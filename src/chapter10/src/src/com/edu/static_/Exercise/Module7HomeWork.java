package src.com.edu.static_.Exercise;

public class Module7HomeWork {
    public static void main(String[] args) {

        Duck duck = new Duck();
        Cat cat = new Cat();
        Dog dog = new Dog();
        Fish fish = new Fish();
        FlyingFish flyingFish = new FlyingFish();

        System.out.println("Duck:");
        System.out.println("Covering: " + duck.getCovering());
        System.out.print("Sound: ");
        duck.makeSound();
        System.out.println("Can fly: " + duck.canFly());
        System.out.println("Number of legs: " + duck.getLegCount());

        System.out.println();

        System.out.println("Cat:");
        System.out.println("Covering: " + cat.getCovering());
        System.out.print("Sound: ");
        cat.makeSound();
        System.out.println("Can fly: " + cat.canFly());
        System.out.println("Number of legs: " + cat.getLegCount());

        System.out.println();

        System.out.println("Dog:");
        System.out.println("Covering: " + dog.getCovering());
        System.out.print("Sound: ");
        dog.makeSound();
        System.out.println("Can fly: " + dog.canFly());
        System.out.println("Number of legs: " + dog.getLegCount());

        System.out.println();

        System.out.println("Fish:");
        System.out.println("Covering: " + fish.getCovering());
        System.out.print("Sound: ");
        fish.makeSound();
        System.out.println("Can fly: " + fish.canFly());
        System.out.println("Number of legs: Not Applicable");

        System.out.println();

        System.out.println("Flying Fish:");
        System.out.println("Covering: " + flyingFish.getCovering());
        System.out.print("Sound: ");
        flyingFish.makeSound();
        System.out.println("Can fly: " + flyingFish.canFly());
        System.out.println("Number of legs: Not Applicable");
    }
}


abstract class Animal {

    String FUR = "fur";
    String FEATHER = "feather";
    String SCALE = "scale";
    String SHELL = "shell";
    String SKIN = "skin";

    abstract String getCovering();

    abstract void makeSound();

    abstract boolean canFly();
}


// Leg count interface
interface LegCount {
    int getLegCount();
}


// Duck
class Duck extends Animal implements LegCount {

    @Override
    String getCovering() {
        return FEATHER;
    }

    @Override
    void makeSound() {
        System.out.println("quack");
    }

    @Override
    boolean canFly() {
        return true;
    }

    @Override
    public int getLegCount() {
        return 2;
    }
}


// Cat
class Cat extends Animal implements LegCount {

    @Override
    String getCovering() {
        return FUR;
    }

    @Override
    void makeSound() {
        System.out.println("meow");
    }

    @Override
    boolean canFly() {
        return false;
    }

    @Override
    public int getLegCount() {
        return 4;
    }
}


// Dog
class Dog extends Animal implements LegCount {

    @Override
    String getCovering() {
        return FUR;
    }

    @Override
    void makeSound() {
        System.out.println("woof");
    }

    @Override
    boolean canFly() {
        return false;
    }

    @Override
    public int getLegCount() {
        return 4;
    }
}


// Fish
class Fish extends Animal {

    @Override
    String getCovering() {
        return SCALE;
    }

    @Override
    void makeSound() {
        System.out.println("blub");
    }

    @Override
    boolean canFly() {
        return false;
    }
}


// Flying Fish
class FlyingFish extends Fish {

    @Override
    boolean canFly() {
        return true;
    }
}