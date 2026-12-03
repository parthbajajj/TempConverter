import java.util.Scanner;

public class TempConvProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x = 0;
        double t;

        while (x != 4) {

            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Celsius to Kelvin");
            System.out.println("4. Exit");
            System.out.println("Enter choice:");

            x = sc.nextInt();

            if (x == 1) {
                System.out.println("Enter temperature:");
                t = sc.nextDouble();
                System.out.println("Result: " + (t * 9.0 / 5.0 + 32));

            } else if (x == 2) {
                System.out.println("Enter temperature:");
                t = sc.nextDouble();
                System.out.println("Result: " + ((t - 32) * 5.0 / 9.0));

            } else if (x == 3) {
                System.out.println("Enter temperature:");
                t = sc.nextDouble();
                System.out.println("Result: " + (t + 273.15));

            } else if (x == 4) {
                System.out.println("Goodbye!");

            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
