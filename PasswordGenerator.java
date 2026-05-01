import java.util.Random;

public class PasswordGenerator {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL_CHARS = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    
    private Random random;
    
    public PasswordGenerator() {
        this.random = new Random();
    }
    
    /**
     * Generate a password with specified criteria
     */
    public String generatePassword(int length, boolean includeUppercase, 
                                   boolean includeLowercase, boolean includeDigits, 
                                   boolean includeSpecial) {
        
        if (length < 4) {
            throw new IllegalArgumentException("Password length must be at least 4 characters");
        }
        
        StringBuilder charPool = new StringBuilder();
        StringBuilder password = new StringBuilder();
        
        // Build character pool based on criteria
        if (includeLowercase) {
            charPool.append(LOWERCASE);
            password.append(LOWERCASE.charAt(random.nextInt(LOWERCASE.length())));
        }
        
        if (includeUppercase) {
            charPool.append(UPPERCASE);
            password.append(UPPERCASE.charAt(random.nextInt(UPPERCASE.length())));
        }
        
        if (includeDigits) {
            charPool.append(DIGITS);
            password.append(DIGITS.charAt(random.nextInt(DIGITS.length())));
        }
        
        if (includeSpecial) {
            charPool.append(SPECIAL_CHARS);
            password.append(SPECIAL_CHARS.charAt(random.nextInt(SPECIAL_CHARS.length())));
        }
        
        if (charPool.length() == 0) {
            throw new IllegalArgumentException("At least one character type must be selected");
        }
        
        // Fill remaining length with random characters from pool
        for (int i = password.length(); i < length; i++) {
            password.append(charPool.charAt(random.nextInt(charPool.length())));
        }
        
        // Shuffle the password to randomize guaranteed characters
        return shuffleString(password.toString());
    }
    
    /**
     * Generate a strong password with default settings
     */
    public String generateStrongPassword(int length) {
        return generatePassword(length, true, true, true, true);
    }
    
    /**
     * Shuffle characters in a string
     */
    private String shuffleString(String input) {
        char[] characters = input.toCharArray();
        
        for (int i = characters.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char temp = characters[i];
            characters[i] = characters[j];
            characters[j] = temp;
        }
        
        return new String(characters);
    }
}