# SimpleCalc – Android App

## About the Project

This project was developed as part of **Mobile Application Development**. The goal of the `SimpleCalc` application is to provide a fully functional calculator supporting basic arithmetic operations while serving as a practical exercise in systematic debugging and error handling using the **Android Studio Debugger**.

The application demonstrates arithmetic computations, input parsing, exception handling (`NumberFormatException`), and comprehensive debugging techniques including conditional breakpoints, variable inspection, step execution, and Logcat analysis.

The application is developed in **Java** using **Android Studio**, with the user interface defined in XML.

## Features

- Two input fields (`EditText`) for entering numeric operands.
- Four core arithmetic operation buttons:
  - **ADD** (`+`) – Calculates the sum of two operands.
  - **SUB** (`-`) – Calculates the difference between two operands.
  - **DIV** (`/`) – Divides the first operand by the second, handling edge cases such as division by zero.
  - **MUL** (`*`) – Multiplies two operands.
- Result display (`TextView`) showing the computed output or error state.
- Robust input validation and `try-catch` exception handling for empty or invalid inputs.

## Technologies Used

- **Language:** Java
- **IDE:** Android Studio
- **UI Design:** XML (ConstraintLayout)
- **Platform:** Android
- **Testing:** JUnit 4 (Unit Tests)
- **Components:** Activity, EditText, Button, TextView, Toast, Log

## Application Structure

The application primarily uses the following files and classes:

- `MainActivity.java` – Handles UI interactions, click listeners (`onAdd`, `onSub`, `onDiv`, `onMul`), input extraction (`getOperand`), exception handling, and result rendering.
- `Calculator.java` – Contains the arithmetic logic and `Operator` enum for performing addition, subtraction, division, and multiplication.
- `CalculatorTest.java` – Unit test suite covering standard arithmetic operations, negative numbers, floating-point numbers, and edge cases (such as division by zero).
- `activity_main.xml` – Defines the main screen layout containing input fields, operation buttons, and the result display.
- `strings.xml` – Contains string resources and labels.
- `AndroidManifest.xml` – Registers the application components.

## How It Works

1. Launch the application to display `MainActivity`.
2. Enter the first numeric value in the top input field.
3. Enter the second numeric value in the bottom input field.
4. Tap one of the operation buttons (**ADD**, **SUB**, **DIV**, **MUL**).
5. The application reads the inputs, performs the requested calculation via `Calculator`, and updates the result text view.
6. If an input field is empty or contains non-numeric text, an error toast is displayed and the result view shows an error state.

## Debugging and Testing

This project emphasizes debugging workflows using Android Studio:
- **Breakpoints:** Regular and conditional breakpoints in `compute()` and `getOperand()`.
- **Step Execution:** Using *Step Over*, *Step Into*, and *Step Out* to trace execution flow.
- **State Inspection:** Using *Frames*, *Variables*, *Watches*, and *Evaluate Expression* to inspect and modify runtime values.
- **Logcat Analysis:** Inspecting logs and tracking `NumberFormatException` stack traces.
- **Automated Tests:** Running JUnit unit tests (`CalculatorTest`) to verify arithmetic correctness across edge cases.

## Installation and Setup

1. Clone this repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
   ```

2. Open **Android Studio**.
3. Select **Open** and choose the cloned project folder.
4. Wait for Gradle to finish syncing.
5. Start an Android emulator or connect an Android device.
6. Click **Run** to build and launch the application.

Replace `YOUR-USERNAME` and `YOUR-REPOSITORY` with your GitHub username and repository name.

## Learning Objectives

This assignment provides practical experience with:

- Building basic interactive calculator functionality in Android.
- Using the Android Studio Debugger (`Debug` mode, breakpoints).
- Navigating code execution with *Step Over*, *Step Into*, and *Step Out*.
- Setting and evaluating conditional breakpoints and watches.
- Inspecting and modifying runtime variables (`Variables`, *Set Value*, *Evaluate Expression*).
- Analyzing exception traces in *Logcat*.
- Handling runtime errors like `NumberFormatException` and division by zero.
- Writing and executing unit tests with JUnit 4.
