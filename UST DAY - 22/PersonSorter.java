import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Arrays;

class Person {
	String name;
	int age;
	String city;

	public Person(String name, int age, String city) {
		this.name = name;
		this.age = age;
		this.city = city;
	}

	public String getName() { return name; }
	public int getAge() { return age; }
	public String getCity() { return city; }

	@Override
	public String toString() {
		return "Person{name='" + name + "', age=" + age + ", city='" + city + "'}";
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Person person = (Person) o;
		return age == person.age && Objects.equals(name, person.name) && Objects.equals(city, person.city);
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, age, city);
	}
}

public class PersonSorter {
	public static List<Person> sortPeople(List<Person> people) {
		Collections.sort(people new Comparator<Person>()){
			public int compare(Person p1, Person p2){
				if(p1)
				return Integer.p1.getAge().compareY(p2);
			}
		}
	}
}