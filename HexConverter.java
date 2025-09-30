package mi.hexconverter;
import java.util.Scanner;

public class HexConverter {
    
    public static int hexDigitToDecimal(char hexDigit) {
        hexDigit = Character.toUpperCase(hexDigit);
        
        if (hexDigit >= '0' && hexDigit <= '9') {
            return hexDigit - '0';
        } else if (hexDigit >= 'A' && hexDigit <= 'F') {
            return 10 + (hexDigit - 'A');
        } else {
            throw new IllegalArgumentException("Invalid hexadecimal digit: " + hexDigit);
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a hexadecimal digit: ");
        String input = scanner.nextLine();
        
        if (input.length() != 1) {
            System.out.println("Error: Please enter exactly one hexadecimal digit.");
            return;
        }
        
        char hexDigit = input.charAt(0);
        
        try {
            int decimalValue = hexDigitToDecimal(hexDigit);
            System.out.println("Hexadecimal digit '" + hexDigit + "' = " + decimalValue + " in decimal");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
