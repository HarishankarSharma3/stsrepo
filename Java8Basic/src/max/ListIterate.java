package max;

import java.util.Arrays;
import java.util.List;

public class ListIterate {

public static void main(String[] args) {
	List<String>names=Arrays.asList("Ram","Shyam","radha");
	System.out.println("for Each");
	names.forEach(name  -> System.out.println(name));
	
	
	Object[] array = names.toArray();
	System.out.println(array);
}
}
