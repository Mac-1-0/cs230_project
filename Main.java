// Team Members: Alex imo, RJ Martin
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== CS 230 Compiler & Assembler ===");
        System.out.println("Format of Inputs / Java Statement :");
        System.out.println("  1) println(\"Your text\");");
        System.out.println("  2) result = num1 + num2;");

        System.out.print("Enter a Java statement: ");
        String input = scanner.nextLine();

        if (input.contains("println")) {
            HandleHi.handleLetters(input);
        } else if (input.contains("=")) {
            HandleAddition.handleAddition(input);
        } else {
            System.out.println("Invalid input.");
        }

        scanner.close();
    }
}
