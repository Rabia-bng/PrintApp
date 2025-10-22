public class PrinterApp {
    public static void main(String[] args) {
        String creator;
        int number1, number2;
        int multiplication, addition, subtraction;
        double division;
         // Assign values
        creator = "Your Name";
        number1 = 5;
        number2 = 2;
        System.out.println("Printer App");
        System.out.print("This app is made by: ");
        System.out.println(creator);
        // Print values of numbers
        System.out.println("The value of number1 is " + number1);
        System.out.println("The value of number2 is " + number2);
        multiplication = number1 * number2;
        System.out.println(number1 + " * " + number2 + " = " + multiplication);
        addition = number1 + number2;
        System.out.println(number1 + " + " + number2 + " = " + addition);
        // Subtraction
        subtraction = number1 - number2;
        System.out.println(number1 + " - " + number2 + " = " + subtraction);
        division = (double) number1 / number2;
        System.out.println(number1 + " / " + number2 + " = " + division);
    }
}

