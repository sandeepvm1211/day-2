package day2;

public class demo8 {
	int a;
	int b;

	void m1(int a, int b) {
		this.a = a;
		this.b = b;
	}

	void m2() {
		System.out.println(a + b);
	}

	public static void main(String[] args) {
		demo8 vv = new demo8();
		vv.m1(4, 3);
		vv.m2();
	}
}
