# Project Documentation: Temperature Converter

## 1. Introduction
The Temperature Converter is a simple Java console application. It helps users convert a temperature value between Celsius, Fahrenheit, and Kelvin scales.

## 2. Objectives
- Implement temperature conversion formulas in Java.
- Practice methods, conditional statements, switch-case, and user input.
- Validate user input and display readable results.

## 3. Project Scope
The program supports six conversions: Celsius to Fahrenheit, Fahrenheit to Celsius, Celsius to Kelvin, Kelvin to Celsius, Fahrenheit to Kelvin, and Kelvin to Fahrenheit. It runs in a terminal and does not require external libraries.

## 4. Conversion Formulas
- Fahrenheit = (Celsius × 9/5) + 32
- Celsius = (Fahrenheit − 32) × 5/9
- Kelvin = Celsius + 273.15
- Celsius = Kelvin − 273.15
- Fahrenheit to Kelvin: convert Fahrenheit to Celsius, then Celsius to Kelvin.
- Kelvin to Fahrenheit: convert Kelvin to Celsius, then Celsius to Fahrenheit.

## 5. Algorithm
1. Start the program.
2. Display the six conversion options.
3. Read and validate the user's menu choice.
4. Read and validate the temperature value.
5. Reject negative input when the source unit is Kelvin.
6. Call the appropriate conversion method using a switch statement.
7. Display the converted value to two decimal places.
8. Close the scanner and stop.

## 6. Test Cases
| Test | Choice | Input | Expected output |
|---|---:|---:|---|
| Celsius to Fahrenheit | 1 | 37 | 98.60 Fahrenheit |
| Fahrenheit to Celsius | 2 | 98.6 | 37.00 Celsius |
| Celsius to Kelvin | 3 | 0 | 273.15 Kelvin |
| Kelvin to Celsius | 4 | 273.15 | 0.00 Celsius |
| Fahrenheit to Kelvin | 5 | 32 | 273.15 Kelvin |
| Kelvin to Fahrenheit | 6 | 273.15 | 32.00 Fahrenheit |
| Invalid menu | 9 | — | Invalid choice message |
| Negative Kelvin | 4 | -5 | Invalid temperature message |

## 7. Validation
The program checks that the menu choice is an integer from 1 to 6 and that the temperature is numeric. Negative Kelvin values are rejected because Kelvin is an absolute temperature scale.

## 8. Limitations
- The application handles one conversion per execution.
- It uses a command-line interface.
- It does not provide a graphical user interface or store conversion history.

## 9. Future Enhancements
- Add a repeat-conversion loop.
- Build a graphical interface using Swing or JavaFX.
- Add conversion history and unit selection.

## 10. Conclusion
The project demonstrates basic Java programming concepts through a practical temperature conversion task.
