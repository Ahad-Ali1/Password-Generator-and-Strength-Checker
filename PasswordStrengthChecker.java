import java.util.regex.Pattern;

public class PasswordStrengthChecker {
    
    // Regex patterns
    private static final Pattern LOWERCASE_PATTERN = Pattern.compile("[a-z]");
    private static final Pattern UPPERCASE_PATTERN = Pattern.compile("[A-Z]");
    private static final Pattern DIGIT_PATTERN = Pattern.compile("[0-9]");
    private static final Pattern SPECIAL_CHAR_PATTERN = Pattern.compile("[!@#$%^&*()_+\\-=\\[\\]{}|;:,.<>?]");
    private static final Pattern SEQUENTIAL_PATTERN = Pattern.compile("(012|123|234|345|456|567|678|789|890|abc|bcd|cde|def|efg|fgh|ghi|hij|ijk|jkl|klm|lmn|mno|nop|opq|pqr|qrs|rst|stu|tuv|uvw|vwx|wxy|xyz)");
    private static final Pattern REPEATED_PATTERN = Pattern.compile("(.)\\1{2,}");
    
    public enum StrengthLevel {
        VERY_WEAK("Very Weak", 0),
        WEAK("Weak", 1),
        MODERATE("Moderate", 2),
        STRONG("Strong", 3),
        VERY_STRONG("Very Strong", 4);
        
        private final String label;
        private final int level;
        
        StrengthLevel(String label, int level) {
            this.label = label;
            this.level = level;
        }
        
        public String getLabel() {
            return label;
        }
        
        public int getLevel() {
            return level;
        }
    }
    
    /**
     * Check password strength and return detailed analysis
     */
    public PasswordAnalysis analyzePassword(String password) {
        if (password == null || password.isEmpty()) {
            return new PasswordAnalysis(StrengthLevel.VERY_WEAK, 0, "Password cannot be empty");
        }
        
        int score = 0;
        StringBuilder feedback = new StringBuilder();
        
        // Length check
        int length = password.length();
        if (length >= 8) score += 20;
        if (length >= 12) score += 10;
        if (length >= 16) score += 10;
        
        if (length < 8) {
            feedback.append("• Password should be at least 8 characters long\n");
        }
        
        // Character variety checks
        boolean hasLower = LOWERCASE_PATTERN.matcher(password).find();
        boolean hasUpper = UPPERCASE_PATTERN.matcher(password).find();
        boolean hasDigit = DIGIT_PATTERN.matcher(password).find();
        boolean hasSpecial = SPECIAL_CHAR_PATTERN.matcher(password).find();
        
        if (hasLower) score += 10;
        else feedback.append("• Add lowercase letters\n");
        
        if (hasUpper) score += 10;
        else feedback.append("• Add uppercase letters\n");
        
        if (hasDigit) score += 10;
        else feedback.append("• Add numbers\n");
        
        if (hasSpecial) score += 15;
        else feedback.append("• Add special characters (!@#$%^&*)\n");
        
        // Variety bonus
        int varietyCount = (hasLower ? 1 : 0) + (hasUpper ? 1 : 0) + 
                          (hasDigit ? 1 : 0) + (hasSpecial ? 1 : 0);
        if (varietyCount == 4) score += 15;
        
        // Check for common patterns (penalty)
        if (SEQUENTIAL_PATTERN.matcher(password.toLowerCase()).find()) {
            score -= 10;
            feedback.append("• Avoid sequential characters (abc, 123)\n");
        }
        
        if (REPEATED_PATTERN.matcher(password).find()) {
            score -= 10;
            feedback.append("• Avoid repeated characters (aaa, 111)\n");
        }
        
        // Check for common passwords
        if (isCommonPassword(password)) {
            score -= 20;
            feedback.append("• This is a commonly used password\n");
        }
        
        // Ensure score is between 0 and 100
        score = Math.max(0, Math.min(100, score));
        
        StrengthLevel strength = determineStrength(score);
        
        if (feedback.length() == 0) {
            feedback.append("• Excellent password!");
        }
        
        return new PasswordAnalysis(strength, score, feedback.toString());
    }
    
    /**
     * Determine strength level based on score
     */
    private StrengthLevel determineStrength(int score) {
        if (score >= 80) return StrengthLevel.VERY_STRONG;
        if (score >= 60) return StrengthLevel.STRONG;
        if (score >= 40) return StrengthLevel.MODERATE;
        if (score >= 20) return StrengthLevel.WEAK;
        return StrengthLevel.VERY_WEAK;
    }
    
    /**
     * Check if password is in common password list
     */
    private boolean isCommonPassword(String password) {
        String lowerPassword = password.toLowerCase();
        String[] commonPasswords = {
            "password", "123456", "12345678", "qwerty", "abc123", 
            "monkey", "letmein", "trustno1", "dragon", "baseball",
            "iloveyou", "master", "sunshine", "ashley", "bailey",
            "passw0rd", "shadow", "superman", "qazwsx", "michael"
        };
        
        for (String common : commonPasswords) {
            if (lowerPassword.equals(common) || lowerPassword.contains(common)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Inner class to hold password analysis results
     */
    public static class PasswordAnalysis {
        private final StrengthLevel strength;
        private final int score;
        private final String feedback;
        
        public PasswordAnalysis(StrengthLevel strength, int score, String feedback) {
            this.strength = strength;
            this.score = score;
            this.feedback = feedback;
        }
        
        public StrengthLevel getStrength() {
            return strength;
        }
        
        public int getScore() {
            return score;
        }
        
        public String getFeedback() {
            return feedback;
        }
        
        @Override
        public String toString() {
            return String.format("Strength: %s (Score: %d/100)\nFeedback:\n%s", 
                               strength.getLabel(), score, feedback);
        }
    }
}