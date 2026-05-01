import java.util.Scanner;

public class PasswordUtils {
    
    /**
     * Display a visual strength meter
     */
    public static void displayStrengthMeter(int score) {
        int bars = score / 10;
        System.out.print("Strength Meter: [");
        
        for (int i = 0; i < 10; i++) {
            if (i < bars) {
                if (score < 40) System.out.print("█");      // Red zone
                else if (score < 60) System.out.print("█"); // Yellow zone
                else System.out.print("█");                 // Green zone
            } else {
                System.out.print("░");
            }
        }
        System.out.println("] " + score + "%");
    }
    
    /**
     * Get color code based on strength
     */
    public static String getStrengthColor(PasswordStrengthChecker.StrengthLevel strength) {
        switch (strength) {
            case VERY_WEAK: return "🔴";
            case WEAK: return "🟠";
            case MODERATE: return "🟡";
            case STRONG: return "🟢";
            case VERY_STRONG: return "🔵";
            default: return "⚪";
        }
    }
    
    /**
     * Get password generation options from user
     */
    public static int getPasswordLength(Scanner scanner) {
        int length;
        while (true) {
            System.out.print("Enter password length (4-50): ");
            try {
                length = Integer.parseInt(scanner.nextLine());
                if (length >= 4 && length <= 50) {
                    return length;
                } else {
                    System.out.println("Please enter a number between 4 and 50.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
    
    /**
     * Get yes/no input from user
     */
    public static boolean getYesNoInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            } else if (input.equals("n") || input.equals("no")) {
                return false;
            } else {
                System.out.println("Please enter 'y' or 'n'.");
            }
        }
    }
    
    /**
     * Display a formatted box around text
     */
    public static void displayBox(String title, String content) {
        int width = 60;
        System.out.println("╔" + "═".repeat(width) + "╗");
        System.out.println("║" + centerText(title, width) + "║");
        System.out.println("╠" + "═".repeat(width) + "╣");
        
        String[] lines = content.split("\n");
        for (String line : lines) {
            System.out.println("║ " + padRight(line, width - 2) + " ║");
        }
        
        System.out.println("╚" + "═".repeat(width) + "╝");
    }
    
    /**
     * Center text within a given width
     */
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text + 
               " ".repeat(Math.max(0, width - text.length() - padding));
    }
    
    /**
     * Pad string to the right
     */
    private static String padRight(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }
        return text + " ".repeat(width - text.length());
    }
}