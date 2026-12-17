
public class Student {

    String name;

    // Static method
    static void displaycollege() {
        System.out.println("NGP COLLEGE");
    }

    // Instance method
    void displayName() {
        System.out.println("Student name: " + name);
    }

    public static void main(String[] args) {

        // Calling static method
        Student.displaycollege();

        // First student object
        Student s1 = new Student();
        s1.name = "ABC";

        // Second student object
        Student s2 = new Student();
        s2.name = "XYZ";

        // Calling instance method
        s1.displayName();
        s2.displayName();
    }
}


    
    

