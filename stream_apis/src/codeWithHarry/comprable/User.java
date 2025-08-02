package codeWithHarry.comprable;

public class User implements Comparable<User>{
	int age;
	String name;
	
	public User(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}
	
	@Override
	public int compareTo(User u) {
		return Integer.compare(this.age,u
				.age);
	}


	@Override
	public String toString() {
		return "User [age=" + age + ", name=" + name + "]";
	}
	

}
