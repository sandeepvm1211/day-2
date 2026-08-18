package day2;

class Parents2 {
	private int a;

	public int getA() {
		return a;
	}

	public void setA(int a) {
		this.a = a;
	}

}

public class demo9 extends Parents2 {

	public static void main(String[] args) {
		demo9 test = new demo9();// object
		test.setA(11);
		int aa = test.getA();
		System.out.println(aa);
	}
}