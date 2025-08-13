public class Test2{

    public static void main(String[] args) {

        int number = 10;
        int sum = 0;

        for (int i = 1; i <= number; i++) {
            sum += i;
        }

        System.out.println("The sum of numbers from 1 to " + number + " is: " + sum);

        System.out.println("------------------------------------------");

        int counter = 0;
        while (counter < 5) {
            System.out.println("This is iteration " + (counter + 1) + " of the while loop.");
            counter++;
        }

        System.out.println("------------------------------------------");

        int score = 85;
        if (score >= 90) {
            System.out.println("You got an A!");
        } else if (score >= 80) {
            System.out.println("You got a B!");
        } else {
            System.out.println("You need to work harder.");
        }

        System.out.println("------------------------------------------");

        String dayOfWeek = "Wednesday";
        switch (dayOfWeek) {
            case "Monday":
                System.out.println("It's the start of the week.");
                break;
            case "Friday":
                System.out.println("It's almost the weekend!");
                break;
            case "Saturday":
            case "Sunday":
                System.out.println("It's the weekend!");
                break;
            default:
                System.out.println("It's a regular weekday.");
        }
    }
}
