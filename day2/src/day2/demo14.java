package day2;

interface GrandParent2 {
    void bp();
}

interface Parent5{
    void cancer();
}

public class demo14 implements GrandParent2, Parent5 {

    public void bp() {
        System.out.println("understand bp");
    }

    public void cancer() {
        System.out.println("understand cancer");
    }

    public static void main(String[] args) {

        demo14 bb = new demo14();

        bb.bp();
        bb.cancer();
    }
}