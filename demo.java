public class Calculator {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        int x = 10;
        int y = 20;

        int result = add(x, y);

        System.out.println("Sum = " + result);
    }
}