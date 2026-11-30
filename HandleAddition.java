public class HandleAddition {
    public static void handleAddition(String input) {
        int equalIndex = input.indexOf("=");
        int plusIndex = input.indexOf("+");
        int semiIndex = input.indexOf(";");

        String variableName = input.substring(0, equalIndex - 1).trim();
        String str1 = input.substring(equalIndex + 1, plusIndex).trim();
        String str2 = input.substring(plusIndex + 1, semiIndex).trim();

        int num1 = Integer.parseInt(str1);
        int num2 = Integer.parseInt(str2);

        StringBuilder hex1 = new StringBuilder(Integer.toHexString(num1).toUpperCase());
        StringBuilder hex2 = new StringBuilder(Integer.toHexString(num2).toUpperCase());

        while (hex1.length() < 4) {
            hex1.insert(0, "0");
        }
        while (hex2.length() < 4) {
            hex2.insert(0, "0");
        }
 
        String assembly = "";
        assembly += "LDWA 0x" + hex1 + ", i\n";
        assembly += "ADDA 0x" + hex2 + ", i\n";
        assembly += "STWA " + variableName + ", d\n";
        assembly += "STOP\n.END";

        String machine = "";
        machine += "C0 " + hex1.substring(0, 2) + " " + hex1.substring(2, 4) + " ";
        machine += "60 " + hex2.substring(0, 2) + " " + hex2.substring(2, 4) + " ";
        machine += "E1 00 0A 00 00 00 zz";

        System.out.println("\nAssembly Code:");
        System.out.println(assembly);

        System.out.println("\nMachine Code:");
        System.out.println(machine);
    }
}
