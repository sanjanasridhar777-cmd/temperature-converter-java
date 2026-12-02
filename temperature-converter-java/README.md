# Temperature Converter (Java)

## Internship Details
- **Intern ID:** CIS589
- **Full Name:** Sanjana s
- **Number of Weeks:** 4
- **Project Name:** Temperature Converter

## Project Scope
This project is a menu-driven Java console application that converts temperatures between Celsius, Fahrenheit, and Kelvin. It supports all six conversion directions, validates menu and numeric input, and prevents negative Kelvin values.

## Features
- Celsius ↔ Fahrenheit
- Celsius ↔ Kelvin
- Fahrenheit ↔ Kelvin
- Input validation and clear error messages
- Two-decimal output formatting
- Commented, beginner-friendly Java source code

## Technologies
- Java (JDK 8 or later)
- `Scanner` class for console input

## Project Structure
```text
temperature-converter-java/
├── src/
│   └── TemperatureConverter.java
├── screenshots/
│   └── sample-output.png
├── docs/
│   └── PROJECT_DOCUMENTATION.md
├── sample-output.txt
└── README.md
```

## How to Compile and Run
Open a terminal in the project folder and run:

```bash
javac -d out src/TemperatureConverter.java
java -cp out TemperatureConverter
```

On Windows, the same commands work in Command Prompt or PowerShell if Java is installed and configured in PATH.

## Sample Run
```text
================================
       TEMPERATURE CONVERTER
================================
1. Celsius to Fahrenheit
2. Fahrenheit to Celsius
3. Celsius to Kelvin
4. Kelvin to Celsius
5. Fahrenheit to Kelvin
6. Kelvin to Fahrenheit
Enter your choice (1-6): 1
Enter the temperature: 37
37.00 Celsius = 98.60 Fahrenheit
```

See [`sample-output.txt`](sample-output.txt) and [`screenshots/sample-output.png`](screenshots/sample-output.png).

## Documentation
Detailed project explanation, formulas, algorithm, test cases, and limitations are available in [`docs/PROJECT_DOCUMENTATION.md`](docs/PROJECT_DOCUMENTATION.md).

## Repository
Create a new public or private GitHub repository named `temperature-converter-java` for this project. Upload the contents of this folder to that repository.

## Author
Sanjana s
