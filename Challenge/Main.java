import java.util.*;

class Person implements Comparable<Person> {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Person other) {
        return this.age - other.age;  // Natural ordering by age
    }
}

class NameComparator implements Comparator<Person> {
    @Override
    public int compare(Person p1, Person p2) {
        return p1.name.compareTo(p2.name);  // Comparator for sorting by name
    }
}

public class Main {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));

        // Sorting by natural ordering (by age)
        Collections.sort(people);
        System.out.println("Sorted by age:");
        for (Person person : people) {
            System.out.println(person.name + " " + person.age);
        }

        // Sorting by custom comparator (by name)
        Collections.sort(people, new NameComparator());
        System.out.println("\nSorted by name:");
        for (Person person : people) {
            System.out.println(person.name + " " + person.age);
        }
    }
}
