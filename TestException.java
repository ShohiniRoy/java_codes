public class TestException{

    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("An error occurred: Division by zero is not allowed.");
            System.out.println("Exception message: " + e.getMessage());
        } finally {
            System.out.println("This 'finally' block always executes.");
        }

        System.out.println("------------------------------------------");

        try {
            int[] numbers = {1, 2, 3};
            System.out.println("The fourth element is: " + numbers[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("An error occurred: You are trying to access an invalid index of an array.");
            System.out.println("Exception message: " + e.getMessage());
        } finally {
            System.out.println("This 'finally' block also always executes.");
        }
    }
}
