// Define a POJO class named "Person"
public class Person {
    private String name;
    private int age;
    
    public Person() {
        // Default constructor
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
}

// Use the POJO class in a Java program
public class Main {
    public static void main(String[] args) {
        // Create a Person object
        Person person = new Person();
        
        // Set the values of the Person object
        person.setName("Jack");
        person.setAge(30);
        
        // Get the values of the Person object
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
    }
}

