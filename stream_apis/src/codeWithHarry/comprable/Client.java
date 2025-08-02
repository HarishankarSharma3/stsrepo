package codeWithHarry.comprable;

import java.util.ArrayList;
import java.util.List;

public class Client implements Comparable<User> {
public static void main(String[] args) {
	List<User> list=new ArrayList<User>();
	list.add(new User(40,"ram"));
	list.add(new User(75,"Pawan"));
	list.add(new User(4,"Shyam"));
	
	list.add(new User(25,"Ravi"));
	list.add(new User(5,"Bhola"));
	list.add(new User(85,"Saurabh"));
	list.add(new User(45,"Raja"));

}

@Override
public int compareTo(User o) {
	return 0;
}

}
