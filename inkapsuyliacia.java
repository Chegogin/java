// Класс, демонстрирующий инкапсуляцию
class Student {
    
    private String name;
    private int age;
    private double gpa;
    
    
    public Student(String name, int age) {
        setName(name);
        setAge(age);
        this.gpa = 0.0;
    }
    
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    
    public void setName(String name) {
        if (name != null && name.length() >= 2) {
            this.name = name;
        } else {
            this.name = "Unknown";
        }
    }
    
    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        } else {
            this.age = 18;
        }
    }
    
    
    public void updateGpa(double newGrade) {
        if (newGrade >= 0.0 && newGrade <= 4.0) {
            this.gpa = newGrade;
        }
    }
    
    public void displayInfo() {
        System.out.println("Student: " + name + ", Age: " + age + ", GPA: " + gpa);
    }
}


public class Main {
    public static void main(String[] args) {
        
        Student student = new Student("Anna", 20);
        
       
        student.displayInfo();
        
        
        student.setAge(21);
        student.updateGpa(3.8);
        student.displayInfo();
        
        
        student.setAge(15); 
        student.updateGpa(5.0); 
        student.displayInfo();
        
        
    }
}