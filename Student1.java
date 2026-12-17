class Student1 {
    String name;
}

class Main {

    static void changeName(Student1 s) {
        s.name = "xyz";
    }

    public static void main(String[] args) {

        Student1 s1 = new Student1();

        s1.name = "ABC";

        System.out.println("Before: " + s1.name);

        changeName(s1);

        System.out.println("After: " + s1.name);
    }
}