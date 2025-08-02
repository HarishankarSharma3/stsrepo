package Max.listTest;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListExmpl {
	
	public static void main(String[] args) {
		
		List<String> lst = new ArrayList<String>();
		lst.add("pankaj");
		lst.add("raju");
		lst.add("Sonu");
		lst.add("modi");
		lst.add("Rishu");
		System.out.println("with out loop..."+lst);
		System.out.println("using for each loop");
		for(String p:lst)
		{
			System.out.println(p);
			}
		
		System.out.println("using for while  loop");
		Iterator<String> it = lst.listIterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
			
		}
		System.out.println("using for for  loop");
		
		for(int i=0;i<lst.size();i++)
		{
			System.out.println(lst.get(i));
		}
		}
	

		
	}


