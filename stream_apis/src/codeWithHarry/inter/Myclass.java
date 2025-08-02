package codeWithHarry.inter;

public class Myclass  implements MyInter{
	
	
	public void m1()
	{
		System.out.println("Ram is good");
	}
public static void main(String[] args) {
	
 MyInter m=new Myclass();
 m.m1();
}
}
