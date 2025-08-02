package Methodssreference;

import java.time.LocalDate;

public class Suff {

	public static void doSuff()
	{
		System.out.println("I am doing tasks"); 
		System.out.println("I am second line ");
		LocalDate now=LocalDate.now();
		System.out.println(now.toString());
		
	}
	public static void threadTask()
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(i*2);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	public  void printNubr()
	{
		for(int i=1;i<=100;i++)
		{
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
}
