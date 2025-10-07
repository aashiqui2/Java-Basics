//! Copy Constructor
class Student {
    String name;
    int rollNo;
    int marks;

    // Parameterized constructor
    public Student(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // Copy constructor
    public Student(Student other) {
        this.name = other.name;
        this.rollNo = other.rollNo;
        this.marks = other.marks;
    }

    // Display method
    public void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Marks: " + marks);
    }
}

public class CopyConstructor {
    public static void main(String[] args) {
        Student s1 = new Student("Amit", 101, 95);
        Student s2 = new Student(s1);  // Copy constructor

        // Modifying s2 to show independence from s1
        s2.name = "Raj";
        s2.marks = 88;

        // Display both objects
        System.out.println("Original Student:");
        s1.display();

        System.out.println("Copied Student:");
        s2.display();
    }
}
