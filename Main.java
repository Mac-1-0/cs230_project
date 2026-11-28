
// Team Members: Alex imo,

import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== CS 230 Compiler & Assembler ===");
        System.out.println("Format of Inputs / Java Statement :");
        System.out.println("  1) println(\"Your text\");");
        System.out.println("  2) result = num1 + num2;");

        System.out.print("Enter a Java statement: ");
        String input = scanner.nextLine();

        if (input.contains("println")) {
            handleletters(input);
        } else if (input.contains("+")) {
            handleAddition(input);
        } else {
            System.out.println("Invalid input.");
        }

        scanner.close();
    }

    public static void handleletters(String input) {
        int start = input.indexOf("\"") + 1;
        int end = input.lastIndexOf("\"");
        String text = input.substring(start, end);

        String assembly = "";
        String machine = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            String hex = Integer.toHexString(ch).toUpperCase();

            if (hex.length() == 1) {
                hex = "0" + hex;
            }

            assembly += "LDBA 0x" + hex + ", i\n";
            assembly += "STBA 0xFC16, d\n";

            machine += "D0 00 " + hex + " F1 FC 16 ";
        }

        assembly += "STOP\n.END";
        machine += "00";

        System.out.println("\nAssembly Code:");
        System.out.println(assembly);

        System.out.println("\nMachine Code:");
        System.out.println(machine);
    }

    public static void handleAddition(String input) {
        int equalIndex = input.indexOf("=");
        int plusIndex = input.indexOf("+");
        int semiIndex = input.indexOf(";");

        String str1 = input.substring(equalIndex + 1, plusIndex).trim();
        String str2 = input.substring(plusIndex + 1, semiIndex).trim();

        int num1 = Integer.parseInt(str1);
        int num2 = Integer.parseInt(str2);

        String hex1 = Integer.toHexString(num1).toUpperCase();
        String hex2 = Integer.toHexString(num2).toUpperCase();

        while (hex1.length() < 4) {
            hex1 = "0" + hex1;
        }
        while (hex2.length() < 4) {
            hex2 = "0" + hex2;
        }

        String assembly = "";
        assembly += "LDWA 0x" + hex1 + ", i\n";
        assembly += "ADDA 0x" + hex2 + ", i\n";
        assembly += "STWA 0x000D, d\n";
        assembly += "STOP\n.END";

        String machine = "";
        machine += "C0 " + hex1.substring(0, 2) + " " + hex1.substring(2, 4) + " ";
        machine += "60 " + hex2.substring(0, 2) + " " + hex2.substring(2, 4) + " ";
        machine += "E1 00 0D 00";

        System.out.println("\nAssembly Code:");
        System.out.println(assembly);

        System.out.println("\nMachine Code:");
        System.out.println(machine);
    }
}