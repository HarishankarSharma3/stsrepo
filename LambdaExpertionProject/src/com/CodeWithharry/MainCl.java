package com.CodeWithharry;

public class MainCl {

	public static void main(String[] args) {
		System.out.println("My program started...");
		
		/*
		 * MyInter myInter= new MyInterImpl(); myInter.sayHello();
		 */
		/*
		 * MyInter myInter=new MyInter() {
		 * 
		 * @Override public void sayHello() { {
		 * System.out.println("This is frist anonymous class"); }
		 * 
		 * } }; myInter.sayHello(); MyInter i = new MyInter() {
		 * 
		 * @Override public void sayHello() {
		 * System.err.println("this is second anonymous class");
		 * 
		 * } };
		 * 
		 * i.sayHello();
		 */
		
		//using our functional interface 
		
		MyInter i=()->{
			System.out.println("i am frist time using lambda expertion");
		};
		i.sayHello();
		
		SumInter isum=(a,b)-> a+b;
		System.out.println(isum.sum(12, 67));
		System.out.println(isum.sum(55, 67));
		
		LenghtImpl leng= str ->str.length();
		System.out.println(leng.getLength("harryshnakar"));
		
	}
}
