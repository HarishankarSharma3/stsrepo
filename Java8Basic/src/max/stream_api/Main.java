package max.stream_api;

public class Main  {
  public static void main(String []args) {
	  // using our interface  with the help of lambda 
MyInter myInter=(a,b) -> a+b;
System.out.println(myInter.sum(2, 6));
System.out.println(myInter.sum(7, 5));


LenghtInter leghtInter=(str -> str.length());
System.out.println("Str Lenght--"+leghtInter.getLenght("Harishnakr sharma"));
	  
  }

}
