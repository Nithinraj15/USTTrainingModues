import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

class Student {
	private String id;
	private String name;

	public Student(String id, String name) {
		this.id = id;
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(this == null | getClass() != o.getClass()) return false;
		Student stu = (Student) o;
		return Objects.equals(id, stu.id);
	}

	@Override
	public int hashCode() {
		// Your code here
		return Objects.hash(id);
	}
}

class Course {
	private String code;
	private String title;

	public Course(String code, String title) {
		// Your code here
		this.code = code;
		this.title = title;
	}

	public String getCode() {
		return code;
	}

	public String getTitle() {
		return title;
	}

	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(this == null | getClass() != o.getClass()) return false;
		Course stu = (Course) o;
		return Objects.equals(code, stu.code);
	}

	@Override
	public int hashCode() {
		// Your code here
		return Objects.hash(code);
	}
}

public class CourseEnrollmentSystem {
	private Map<Student, Set<Course>> studentEnrollments;
	private Map<Course, Set<Student>> courseEnrollments;

	public CourseEnrollmentSystem() {
		this.studentEnrollments = new HashMap<>();
		this.courseEnrollments = new HashMap<>();
	}

	public boolean enrollStudentInCourse(Student student, Course course) {
		studentEnrollments.putIfAbsent(student , new HashSet<>());
		Set<Course> studentEnroll = studentEnrollments.get(student);
		if(studentEnroll.contains(course)) return false;
		studentEnroll.add(course);
		courseEnrollments.putIfAbsent(course, new HashSet<>());
		Set<Student> courseStudents  = courseEnrollments.get(course);
		courseStudents.add(student);
	return true;
	}

	public Set<Student> getCourseStudents(Course course) {
		
		return courseEnrollments.getOrDefault(course, new HashSet<>());
	}
}