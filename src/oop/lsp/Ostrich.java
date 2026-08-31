package oop.lsp;

//is a moveable only
public class Ostrich implements Moveable{
    @Override
    public void move() {
        System.out.println("ostrich move thud thud");
    }
}
