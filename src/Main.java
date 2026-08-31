import oop.lsp.*;

void main() {
    Penguin penguin = new Penguin();
    Sparrow sparrow = new Sparrow();
    Ostrich ostrich = new Ostrich();
    Eagle eagle = new Eagle();

    penguin.move();
    //penguin.fly(); is an error at compile time because penguin is moveable but not flyable

    sparrow.move(); // sparrow is a moveable
    sparrow.fly(); // sparrow is also a flyable, therefore it can do both

    ostrich.move();
    //ostrich.fly(); does not work for the same reason as penguin

    eagle.move();
    eagle.fly();
}
