import java.util.Scanner;

/**
 * Temperature Converter
 * Converts temperatures between Celsius, Fahrenheit, and Kelvin.
 */
public class TemperatureConverter {

    // Convert Celsius to Fahrenheit.
    private static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    // Convert Fahrenheit to Celsius.
    private static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    // Convert Celsius to Kelvin.
    private static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    // Convert Kelvin to Celsius.
    private static double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    // Convert Fahrenheit to Kelvin.
    private static double fahrenheitToKelvin(double fahrenheit) {
        return celsiusToKelvin(fahrenheitToCelsius(fahrenheit));
    }

    // Convert Kelvin to Fahrenheit.
    private static double kelvinToFahrenheit(double kelvin) {
        return celsiusToFahrenheit(kelvinToCelsius(kelvin));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        double temperature;
        double result;

        System.out.println("================================");
        System.out.println("       TEMPERATURE CONVERTER");
        System.out.println("================================");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.println("4. Kelvin to Celsius");
        System.out.println("5. Fahrenheit to Kelvin");
        System.out.println("6. Kelvin to Fahrenheit");
        System.out.print("Enter your choice (1-6): ");

        // Check that the menu choice is an integer.
        if (!input.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number from 1 to 6.");
            input.close();
            return;
        }
        choice = input.nextInt();

        if (choice < 1 || choice > 6) {
            System.out.println("Invalid choice. Please run the program again.");
            input.close();
            return;
        }

        System.out.print("Enter the temperature: ");

        // Check that the temperature is numeric.
        if (!input.hasNextDouble()) {
            System.out.println("Invalid temperature. Please enter a numeric value.");
            input.close();
            return;
        }
        temperature = input.nextDouble();

        // Kelvin cannot be below absolute zero.
        if ((choice == 4 || choice == 6) && temperature < 0) {
            System.out.println("Invalid temperature: Kelvin cannot be negative.");
            input.close();
            return;
        }

        switch (choice) {
            case 1:
                result = celsiusToFahrenheit(temperature);
                System.out.printf("%.2f Celsius = %.2f Fahrenheit%n", temperature, result);
                break;
            case 2:
                result = fahrenheitToCelsius(temperature);
                System.out.printf("%.2f Fahrenheit = %.2f Celsius%n", temperature, result);
                break;
            case 3:
                result = celsiusToKelvin(temperature);
                System.out.printf("%.2f Celsius = %.2f Kelvin%n", temperature, result);
                break;
            case 4:
                result = kelvinToCelsius(temperature);
                System.out.printf("%.2f Kelvin = %.2f Celsius%n", temperature, result);
                break;
            case 5:
                result = fahrenheitToKelvin(temperature);
                System.out.printf("%.2f Fahrenheit = %.2f Kelvin%n", temperature, result);
                break;
            case 6:
                result = kelvinToFahrenheit(temperature);
                System.out.printf("%.2f Kelvin = %.2f Fahrenheit%n", temperature, result);
                break;
            default:
                System.out.println("Unexpected error.");
        }

        input.close();
    }
}
