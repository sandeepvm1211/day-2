package day2;

class GrandParent3 {

    void bp() {
        System.out.println("understand bp");
    }
}

class Parent4 extends GrandParent3 {

    void cancer() {
        System.out.println("understand cancer");
    }
}

public class demo13 extends Parent4{

    public static void main(String[] args) {

        demo13 bb = new demo13();

        bb.bp();
        bb.cancer();
    }
}