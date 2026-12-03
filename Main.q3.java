class Student {
    private String name;
    private int age;
    private double grade;

    Student(String name, int age, double grade) {
        setName(name); setAge(age); setGrade(grade);
    }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be null or blank");
        this.name = name;
    }
    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 5 || age > 100)
            throw new IllegalArgumentException("Age must be between 5 and 100");
        this.age = age;
    }
    public double getGrade() { return grade; }
    public void setGrade(double grade) {
        if (grade < 0 || grade > 20)
            throw new IllegalArgumentException("Grade must be between 0 and 20");
        this.grade = grade;
    }
    public boolean isPassing() { return grade >= 10; }
}
public class Main {
    public static void main(String[] args) {
        Student student = new Student("Ali", 20, 15);
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Grade: " + student.getGrade());
        System.out.println("Passing: " + student.isPassing());
        // student.setAge(120); // Throws IllegalArgumentException
    }
}