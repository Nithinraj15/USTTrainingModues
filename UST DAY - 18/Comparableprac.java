import java.util.*;
class Person implements  Comparable<Person>{
    private long ID;
    private String name;
    private String DOB;
    Person( Long ID,String name,String DOB){
        this.ID = ID;
        this.name = name;
        this.DOB = DOB;
    }
     public Long getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getDOB() {
        return DOB;
    }
    public int compareTo(Person other){
        return (int)this.ID - (int)other.ID;
    }
    public String toString() {
        return "Person[ID=" + ID + ", name=" + name + ", DOB=" + DOB + "]";
    }
}

public class Comparableprac {
    public static void main(String[] args) {
        List<Person> persons = new ArrayList<>();
         persons.add(new Person(3L, "John Doe", "1990-01-01"));
         persons.add(new Person(2L, "Alice Smith", "1985-06-15"));
         persons.add(new Person(1L, "Bob Johnson", "1992-03-22"));
         Collections.sort(persons);
        for(Person list : persons){
            System.out.println(list);
        }
         
    }
}
