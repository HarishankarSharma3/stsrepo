package codeWithHarry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Person implements Comparable<Person> {
    private String name;
    private int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Implementing compareTo method from Comparable interface
    @Override
    public int compareTo(Person otherPerson) {
        // Compare based on age
        return Integer.compare(this.age, otherPerson.age);
        
        // Alternative implementation for name comparison:
        // return this.name.compareTo(otherPerson.name);
    }
    
    @Override
    public String toString() {
        return name + " (" + age + ")";
    }

    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));
        
        System.out.println("Before sorting:");
        people.forEach(System.out::println);
        
        Collections.sort(people); // Uses the natural ordering defined by compareTo
        
        System.out.println("\nAfter sorting by age:");
        people.forEach(System.out::println);
    }
}