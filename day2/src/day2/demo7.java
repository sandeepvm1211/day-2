package day2;

public class demo7 {
	int a ;
	int b ;

	void m1(int c,int d ) {
	 a=c;
	 b=d;
	}
	void m2() {
	 System.out.println(a+b);
	}

	public static void main(String[] args) {
		demo7 vv = new demo7();
		vv.m1(4,3);
		vv.m2();
	}
}