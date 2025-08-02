package Max;


import java.util.Scanner;

public class FactorialIterativ {
	
	
	
	 public static void main(String []args){
	 Scanner sc=new Scanner(System.in);
	System.out.println("Enter Your Reverse String s:-");
	String s=sc.nextLine();
	String r="";
	char ch;
	for(int i=0; i<s.length(); i++){
	ch =s.charAt(i);
	r=ch + r;

	}
	System.out.println(r);
	}

	}
