package day2;

public class demo1 {

		void m1() {
			System.out.println("abcd");
		}
		void m1(int a) {
			System.out.println("xyzxyz");
		}
		public static void main(String[] args) {
			demo1 test = new demo1();
			test.m1();
			test.m1(3);
		}
	}
