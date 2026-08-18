package day2;

class GrandParent1 {

    void bp() {
        System.out.println("understand bp");
    }
}

class Parent3 extends GrandParent1 {

    void Cancer() {
        System.out.println("understand Cancer");
    }
}

public class demo12 extends Parent3 {

    public static void main(String[] args) {

        demo12 bb = new demo12();

        bb.bp();
        bb.Cancer();
    }
}