public class HandleHi {
    public static void handleLetters(String input) {
        int start = input.indexOf("\"") + 1;
        int end = input.lastIndexOf("\"");
        String text = input.substring(start, end);

        StringBuilder assemblyBuilder = new StringBuilder();
        StringBuilder machineBuilder = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            String hex = Integer.toHexString(character).toUpperCase();

            if (hex.length() == 1) {
                hex = "0" + hex;
            }

            assemblyBuilder.append("LDBA 0x").append(hex).append(", i\n");
            assemblyBuilder.append("STBA 0xFC16, d\n");

            machineBuilder.append("D0 00 ").append(hex).append(" F1 FC 16 ");
        }

        assemblyBuilder.append("STOP\n.END");
        machineBuilder.append("00");

        System.out.println("\nAssembly Code:");
        System.out.println(assemblyBuilder);

        System.out.println("\nMachine Code:");
        System.out.println(machineBuilder);
    }
}
