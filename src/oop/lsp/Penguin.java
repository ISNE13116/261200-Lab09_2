package oop.lsp;

//is a moveable only
public class Penguin implements Moveable{
    @Override
    public void move() {
        System.out.println("penguin move waddle waddle");
    }
}
