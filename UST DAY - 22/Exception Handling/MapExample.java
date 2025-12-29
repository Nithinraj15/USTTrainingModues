import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        Map<String, List<Integer>> mapstu = new HashMap<>();
        List<Integer> grades = Arrays.asList(85,76,92);
        List<Integer> grades1 = Arrays.asList(91,56,98);
        List<Integer> grades2 = Arrays.asList(95,99,92);
        List<Integer> grades3 = Arrays.asList(67,79,54);
        Student student = new Student("Nithin",22,grades);
        Student student1 = new Student("Kumar",19,grades1);
        Student student2 = new Student("Selva",17,grades2);
        Student student3 = new Student("Priya",25,grades3);
        mapstu.put(student.getName(), grades);
        mapstu.put(student1.getName(), grades1);
        mapstu.put(student2.getName(), grades2);
        mapstu.put(student3.getName(), grades3);
        List<Student> stud = Arrays.asList(student,student1,student2,student3);
        Comparator<Student> ageComparator = new Comparator<Student>(){
            public int compare(Student s1,Student s2){
                return Integer.compare(s1.getAge(), s2.getAge());
            }
        };
      stud.sort(ageComparator);
        for(Map.Entry<String,List<Integer>> mapentr : mapstu.entrySet()){
             System.out.println("Student: " + mapentr.getKey() + ", Grades: " + mapentr.getValue());
        }
        System.out.println("Students sorted by age:");
        for (Student currentStudent : stud) {
            System.out.println("Student: " + currentStudent.getName() + 
                               ", Age: " + currentStudent.getAge() + 
                               ", Grades: " + currentStudent.getGrades());
        }
    }
}