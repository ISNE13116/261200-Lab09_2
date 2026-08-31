package oop.lsp;

// is a flyable, therefore is also a moveable
public class Eagle implements Flyable{
    @Override
    public void move(){
        System.out.println("eagle move tap tap");
    }
    @Override
    public void fly() {
        System.out.println("eagle fly flap flap");
    }
}
