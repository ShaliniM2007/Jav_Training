
public class Method_overloading {

    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static float add(float a, float b) {
        return a + b;
    }

    public static void main(String[] args) {

        System.out.println(add(10, 20));
        System.out.println(subtract(30, 40));
        System.out.println(add(20.5f, 70.2f));

    }
}
