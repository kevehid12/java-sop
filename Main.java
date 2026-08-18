import java.util.Scanner;
import java.security.SecureRandom;

/**
 * Matrix Cipher & Key Generation Suite
 * Developed for Sophia Learning Java Programming Touchstone.
 * Demonstrates object-oriented control structures, methods, string manipulation, 
 * secure random generation, and robust input error handling.
 */
public class Main {
    private static final SecureRandom random = new SecureRandom();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayBootSequence();
        
        boolean running = true;
        while (running) {
            printBanner();
            System.out.print("\033[1;32mSelect interface option [1-3]: \033[0m");
            
            if (!scanner.hasNextInt()) {
                System.out.println("\033[91m[X] Error: Non-numeric signal detected.\033[0m\n");
                scanner.next();
                continue;
            }
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.print("\033[32mEnter target cipher for inspection: \033[0m");
                    String target = scanner.nextLine();
                    evaluatePassword(target);
                    break;
                case 2:
                    System.out.print("\033[32mEnter desired key length (min 8): \033[0m");
                    if (scanner.hasNextInt()) {
                        int len = scanner.nextInt();
                        scanner.nextLine();
                        if (len < 8) {
                            System.out.println("\033[93m[!] Below minimum threshold. Calibrating to 8.\033[0m");
                            len = 8;
                        }
                        generateKey(len);
                    } else {
                        System.out.println("\033[91m[X] Error: Invalid numeric input.\033[0m\n");
                        scanner.next();
                    }
                    break;
                case 3:
                    System.out.println("\n\033[1;32mFree your mind... Goodbye, operator.\033[0m");
                    running = false;
                    break;
                default:
                    System.out.println("\033[91m[X] Invalid command. There is no spoon.\033[0m\n");
            }
        }
        scanner.close();
    }

    public static void displayBootSequence() {
        String[] introLines = {
            "Wake up, operator...",
            "The Matrix has you.",
            "Follow the white rabbit.",
            "Knock, knock, Neo."
        };
        try {
            for (String line : introLines) {
                System.out.println("\033[92m" + line + "\033[0m");
                Thread.sleep(400);
            }
            System.out.println("\n\033[32m[ Decrypting Nebuchadnezzar Mainframe... ]\033[0m\n");
            Thread.sleep(600);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void printBanner() {
        System.out.println("\033[1;32m╔════════════════════════ ACCESS TERMINAL ═══════════════════════════╗");
        System.out.println("║  [1] Audit Cipher Strength & Analyze Complexity                    ║");
        System.out.println("║  [2] Forge Unbreakable Cryptographic Key                          ║");
        System.out.println("║  [3] Unplug from the Matrix (Exit)                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝\033[0m");
    }

    public static void evaluatePassword(String password) {
        int score = 0;
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }

        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        System.out.println("\n\033[32m╔════════════════════════ THE ORACLE'S REPORT ═════════════════════╗");
        System.out.println("║  Cipher Length          : " + String.format("%-36s", password.length()) + " ║");
        System.out.println("║  Uppercase [A-Z]        : " + String.format("%-36s", hasUpper) + " ║");
        System.out.println("║  Lowercase [a-z]        : " + String.format("%-36s", hasLower) + " ║");
        System.out.println("║  Numeric Digits [0-9]   : " + String.format("%-36s", hasDigit) + " ║");
        System.out.println("║  Special Symbols        : " + String.format("%-36s", hasSpecial) + " ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════╣");

        String rating;
        if (score <= 3) {
            rating = "Weak ❌ [Easy to Hack]";
        } else if (score <= 5) {
            rating = "Moderate ⚠️ [Needs Hardening]";
        } else {
            rating = "The One ✅ [Unbreakable Cipher]";
        }

        System.out.println("║  Overall Evaluation     : " + String.format("%-36s", rating) + " ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝\033[0m\n");
    }

    public static void generateKey(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+[]{}<>?";
        StringBuilder sb = new StringBuilder(length);
        
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }

        System.out.println("\n\033[32m╔═════════════════════ ZION KEY GENERATOR ═══════════════════════════╗");
        System.out.println("║  Generated Key          : \033[1;33m" + sb.toString() + "\033[32m");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝\033[0m\n");
    }
}
