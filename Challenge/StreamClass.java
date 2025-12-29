


class Course {
    String title;
    int duration; // in hours

    public Course(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    public String getDetails() {
        return "Course: " + title + ", Duration: " + duration + " hours";
    }

    public String calculateDifficulty() {
        return "Medium"; // default
    }
}

// Subclass: ProgrammingCourse
class ProgrammingCourse extends Course {
    String language;

    public ProgrammingCourse(String title, int duration, String language) {
        super(title, duration);
        this.language = language;
    }

    @Override
    public String getDetails() {
       return "Programming Course: " + title + ", Duration: " + duration + " hours, Language: " + language ;
    }

    @Override
    public String calculateDifficulty() {
        if(language.equalsIgnoreCase("Java") || language.equalsIgnoreCase("C++")){
            return "Hard";
        }else{
        // TODO: implement logic based on language
        return "Easy";
        }
    }
}

// Subclass: DesignCourse
class DesignCourse extends Course {
    String tool;

    public DesignCourse(String title, int duration, String tool) {
        super(title, duration);
        this.tool = tool;
    }

    @Override
    public String getDetails() {
        // TODO: include tool info
        return "Design Course: " + title + "Duration: " + duration + " hours, Tool: " + tool ;
    }

    @Override
    public String calculateDifficulty() {
        // TODO: implement logic based on tool
        if(tool.equalsIgnoreCase("Photoshop")){
            return "Medium";
        }
        return "Easy";
    }
}

// Abstract Instructor class
abstract class Instructor {
    String name;

    public Instructor(String name) {
        this.name = name;
    }

    public abstract void teachCourse(Course c);
}

// ProgrammingInstructor subclass
class ProgrammingInstructor extends Instructor {
    public ProgrammingInstructor(String name) {
        super(name);
    }

    @Override
    public void teachCourse(Course c) {
        System.out.println(name + " Teaching course " + c.title);
        // TODO: implement teaching logic for programming courses
    }
}

// DesignInstructor subclass
class DesignInstructor extends Instructor {
    public DesignInstructor(String name) {
        super(name);
    }

    @Override
    public void teachCourse(Course c) {
        System.out.println(name + " Teaching Designing Course " + c.title);
        // TODO: implement teaching logic for design courses
    }
}

// Main class to test everything
public class StreamClass {
    public static void main(String[] args) {
        // Create some courses
        Course javaCourse = new ProgrammingCourse("Java Basics", 40, "Java");
        Course photoshopCourse = new DesignCourse("Photoshop Essentials", 20, "Photoshop");

        // Store in a polymorphic list
        java.util.List<Course> courses = java.util.Arrays.asList(javaCourse, photoshopCourse);

        // Iterate and demonstrate polymorphism
        for (Course c : courses) {
            System.out.println(c.getDetails());
            System.out.println("Difficulty: " + c.calculateDifficulty());
        }

        // Optional: instructors teaching courses
        Instructor progInstructor = new ProgrammingInstructor("Alice");
        Instructor designInstructor = new DesignInstructor("Bob");

        progInstructor.teachCourse(javaCourse);
        designInstructor.teachCourse(photoshopCourse);
    }
}
