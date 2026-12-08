package Methods;

public class MethodOverloading {
    static int max(int a, int b) {
        return a > b ? a : b;
    }

    static int max(int a, int b, int c) {
        return a > b && a > c ? a : (b > c ? b : c);
    }

    static float max(float a, float b) {
        return a > b ? a : b;
    }

    public static void main(String[] args) {
        System.out.println(max(1, 2));
        System.out.println(max(5f, 7f));
        System.out.println(max(9, 5, 1));
    }
}