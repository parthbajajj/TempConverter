import java.util.Scanner;

public class TempConvProgram {

    private static final int EXIT_OPTION = 4;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int userChoice;

        do {
            displayMenu();
            userChoice = readChoice(scanner);

            if (userChoice == EXIT_OPTION) {
                System.out.println("Goodbye!");
                break;
            }

            double temperature = readTemperature(scanner);

            switch (userChoice) {

                case 1:
                    printResult(
                            TemperatureConverter.celsiusToFahrenheit(temperature)
                    );
                    break;

                case 2:
                    printResult(
                            TemperatureConverter.fahrenheitToCelsius(temperature)
                    );
                    break;

                case 3:
                    printResult(
                            TemperatureConverter.celsiusToKelvin(temperature)
                    );
                    break;
            }

        } while (userChoice != EXIT_OPTION);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\nTemperature Converter");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.println("4. Exit");
    }

    private static int readChoice(Scanner scanner) {

        while (true) {
            System.out.print("Enter choice (1-4): ");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();

                if (choice >= 1 && choice <= EXIT_OPTION) {
                    return choice;
                }
            } else {
                scanner.next();
            }

            System.out.println("Invalid choice. Please enter 1-4.");
        }
    }

    private static double readTemperature(Scanner scanner) {

        while (true) {
            System.out.print("Enter temperature: ");

            if (scanner.hasNextDouble()) {
                double temperature = scanner.nextDouble();

                if (Double.isFinite(temperature)) {
                    return temperature;
                }
            } else {
                scanner.next();
            }

            System.out.println("Invalid input. Please enter a number.");
        }
    }

    private static void printResult(double result) {
        System.out.println("Result: " + result);
    }
}