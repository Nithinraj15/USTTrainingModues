class Student implements Comparable<Student>{
    private String name;
    private int age;
    private double marks;
    public Student(String name, int age, double marks){
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
    public String compareTo(Student other){
        return this.age - other.age;
    }
}

