package Methodssreference;

public class RefTest {
public static void main(String[] args) {
	System.out.println("Learning methods reference...");

//provide the implementation of work
	/*
	 * WorkInter workInter= ()->{ System.out.println("This is do task new method");
	 * 
	 * }; workInter.doTask();
	 */
	WorkInter workInter= Suff::doSuff;
	workInter.doTask();
	Runnable runnable=Suff::threadTask; 
	Thread d=new Thread(runnable);
	d.start();
	
	Suff ob=new Suff();
	Runnable runnable2=ob::printNubr;
	Thread d1=new Thread(runnable2);
	d1.start();
	
	
}
}
