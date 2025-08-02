import java.security.SecureRandom;

public class PasswordGenerator {
    public static void main(String[] args) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";
        SecureRandom rand = new SecureRandom();
        StringBuilder password = new StringBuilder();
        int length = 12;
        for (int i = 0; i < length; i++) {
            password.append(chars.charAt(rand.nextInt(chars.length())));
        }
        System.out.println("Generated Password: " + password);
    }
}
