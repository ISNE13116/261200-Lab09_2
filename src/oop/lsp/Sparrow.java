package oop.lsp;

// is a flyable, therefore is also a moveable
public class Sparrow implements Flyable{
    @Override
    public void move(){
        System.out.println("sparrow move patter patter");
    }
    @Override
    public void fly() {
        System.out.println("sparrow fly flutter flutter");
    }
}
