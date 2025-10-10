package Lesson13_OOP.Liskov;

public class Sparrow extends Bird implements FlyService{

    @Override
    public void eat() {
        System.out.println("eat");
    }

    @Override
    public void fly() {
        System.out.println("fly");
    }
}
