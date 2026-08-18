package day2;
class GrandParent
{
	void bp()
	{
		System.out.println(" understain   bp");
	}
}
class Parent2 extends GrandParent
{
	void cancer()
	{
		System.out.println(" understain");
	}
	
}
public class demo11 extends Parent{

	public static void main(String[] args) {
 		demo11  bb= new demo11();
 		bb.bp();
 		bb.cancer();
	}
}