
import java.util.List;

class Student{
    private String name;
    private int age;
    private List<Integer>grades;

    public Student(String name, int age, List<Integer> grades) {
        this.age = age;
        this.grades = grades;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<Integer> getGrades() {
        return grades;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void setGrades(List<Integer> grades) {
        this.grades = grades;
    }
    public String toString(){
        return "Student{name='" + name + "', age=" + age + ", grades=" + grades + "}";
    }
}