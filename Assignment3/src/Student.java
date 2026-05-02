// Student class is used as value type in the hash table
public class Student {
    private String name;
    private int age;
    private double gpa;

    // Constructor for creating a student object
    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    // Returns student name
    public String getName() {
        return name;
    }

    // Returns student age
    public int getAge() {
        return age;
    }

    // Returns student GPA
    public double getGpa() {
        return gpa;
    }

    // Converts student object to readable string
    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", gpa=" + gpa + "}";
    }
}