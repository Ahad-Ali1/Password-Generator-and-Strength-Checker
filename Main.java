import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static PasswordGenerator generator = new PasswordGenerator();
    private static PasswordStrengthChecker checker = new PasswordStrengthChecker();
    
    public static void main(String[] args) {
        displayWelcome();
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getMenuChoice();
            
            switch (choice) {
                case 1:
                    generateCustomPassword();
                    break;
                case 2:
                    generateStrongPassword();
                    break;
                case 3:
                    checkPasswordStrength();
                    break;
                case 4:
                    generateAndCheck();
                    break;
                case 5:
                    displayPasswordTips();
                    break;
                case 6:
                    running = false;
                    System.out.println("\n👋 Thank you for using Password Generator & Strength Checker!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayWelcome() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("          🔐 PASSWORD GENERATOR & STRENGTH CHECKER 🔐");
        System.out.println("=".repeat(70));
        System.out.println("          Secure your accounts with strong passwords!");
        System.out.println("=".repeat(70) + "\n");
    }
    
    private static void displayMenu() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│           MAIN MENU                     │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("│ 1. Generate Custom Password             │");
        System.out.println("│ 2. Generate Strong Password (Default)   │");
        System.out.println("│ 3. Check Password Strength              │");
        System.out.println("│ 4. Generate & Check Password            │");
        System.out.println("│ 5. Password Security Tips               │");
        System.out.println("│ 6. Exit                                 │");
        System.out.println("└─────────────────────────────────────────┘");
    }
    
    private static int getMenuChoice() {
        System.out.print("\nEnter your choice (1-6): ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void generateCustomPassword() {
        System.out.println("\n🔧 CUSTOM PASSWORD GENERATION");
        System.out.println("─".repeat(50));
        
        int length = PasswordUtils.getPasswordLength(scanner);
        
        boolean includeLowercase = PasswordUtils.getYesNoInput(scanner, 
            "Include lowercase letters (a-z)");
        boolean includeUppercase = PasswordUtils.getYesNoInput(scanner, 
            "Include uppercase letters (A-Z)");
        boolean includeDigits = PasswordUtils.getYesNoInput(scanner, 
            "Include digits (0-9)");
        boolean includeSpecial = PasswordUtils.getYesNoInput(scanner, 
            "Include special characters (!@#$%^&*)");
        
        try {
            String password = generator.generatePassword(length, includeUppercase, 
                                                        includeLowercase, includeDigits, 
                                                        includeSpecial);
            
            System.out.println("\n✅ Generated Password:");
            PasswordUtils.displayBox("YOUR PASSWORD", password);
            
            // Also check its strength
            PasswordStrengthChecker.PasswordAnalysis analysis = checker.analyzePassword(password);
            System.out.println("\n" + PasswordUtils.getStrengthColor(analysis.getStrength()) + 
                             " " + analysis.getStrength().getLabel());
            PasswordUtils.displayStrengthMeter(analysis.getScore());
            
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    
    private static void generateStrongPassword() {
        System.out.println("\n💪 STRONG PASSWORD GENERATION");
        System.out.println("─".repeat(50));
        
        int length = PasswordUtils.getPasswordLength(scanner);
        
        String password = generator.generateStrongPassword(length);
        
        System.out.println("\n✅ Generated Strong Password:");
        PasswordUtils.displayBox("YOUR PASSWORD", password);
        
        PasswordStrengthChecker.PasswordAnalysis analysis = checker.analyzePassword(password);
        System.out.println("\n" + PasswordUtils.getStrengthColor(analysis.getStrength()) + 
                         " " + analysis.getStrength().getLabel());
        PasswordUtils.displayStrengthMeter(analysis.getScore());
    }
    
    private static void checkPasswordStrength() {
        System.out.println("\n🔍 PASSWORD STRENGTH CHECKER");
        System.out.println("─".repeat(50));
        
        System.out.print("Enter password to check: ");
        String password = scanner.nextLine();
        
        PasswordStrengthChecker.PasswordAnalysis analysis = checker.analyzePassword(password);
        
        System.out.println("\n📊 ANALYSIS RESULTS");
        System.out.println("─".repeat(50));
        System.out.println(PasswordUtils.getStrengthColor(analysis.getStrength()) + 
                         " Strength: " + analysis.getStrength().getLabel());
        PasswordUtils.displayStrengthMeter(analysis.getScore());
        System.out.println("\n" + analysis.getFeedback());
    }
    
    private static void generateAndCheck() {
        System.out.println("\n🎲 GENERATE & CHECK PASSWORD");
        System.out.println("─".repeat(50));
        
        System.out.print("How many passwords to generate? (1-10): ");
        int count;
        try {
            count = Integer.parseInt(scanner.nextLine());
            count = Math.max(1, Math.min(10, count));
        } catch (NumberFormatException e) {
            count = 3;
        }
        
        int length = PasswordUtils.getPasswordLength(scanner);
        
        System.out.println("\n📝 Generated Passwords:\n");
        
        for (int i = 1; i <= count; i++) {
            String password = generator.generateStrongPassword(length);
            PasswordStrengthChecker.PasswordAnalysis analysis = checker.analyzePassword(password);
            
            System.out.printf("%d. %s  %s %s (%d/100)%n", 
                i, password, 
                PasswordUtils.getStrengthColor(analysis.getStrength()),
                analysis.getStrength().getLabel(),
                analysis.getScore());
        }
    }
    
    private static void displayPasswordTips() {
        System.out.println("\n💡 PASSWORD SECURITY TIPS");
        System.out.println("─".repeat(70));
        
        String[] tips = {
            "✓ Use at least 12 characters (longer is better)",
            "✓ Include uppercase and lowercase letters",
            "✓ Add numbers and special characters",
            "✓ Avoid common words, names, and dates",
            "✓ Don't use the same password for multiple accounts",
            "✓ Avoid sequential or repeated characters (123, aaa)",
            "✓ Use a password manager to store passwords securely",
            "✓ Change passwords regularly, especially for sensitive accounts",
            "✓ Enable two-factor authentication (2FA) when possible",
            "✓ Never share your passwords with anyone"
        };
        
        for (String tip : tips) {
            System.out.println(tip);
        }
        
        System.out.println("\n📚 Example of Strong Password:");
        System.out.println("   ❌ Weak: password123");
        System.out.println("   ✅ Strong: mK9$pL2@vN4#qR8!");
    }
}