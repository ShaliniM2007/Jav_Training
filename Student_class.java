public class Student_class {

    String name;
    int rollNumber;
    int marks;

    void displayName() {
        System.out.println("Student name: " + name);
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {

        Student_class s1 = new Student_class();

        s1.name = "Anu";
        s1.rollNumber = 101;
        s1.marks = 95;

        s1.displayName();
    }
}

    

