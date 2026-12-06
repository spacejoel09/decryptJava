import java.util.Scanner;

public class Main {
    static final int ALPHABET_SIZE = 26;

    public static String caesarCrypt(String text, int shift) {
        return caesarProcess(text, shift, true);
    }

    public static String caesarDecrypt(String text, int shift) {
        return caesarProcess(text, shift, false);
    }

    private static String caesarProcess(String text, int shift, boolean isEncrypt) {
        int normalizedShift = ((shift % ALPHABET_SIZE) + ALPHABET_SIZE) % ALPHABET_SIZE;
        if (!isEncrypt) {
            normalizedShift = -normalizedShift;
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int pos = c - base;
                int newPos = (pos + normalizedShift + ALPHABET_SIZE) % ALPHABET_SIZE;
                result.append((char) (base + newPos));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String vigenereCrypt(String text, String key) {
        return vigenereProcess(text, key, true);
    }

    public static String vigenereDecrypt(String text, String key) {
        return vigenereProcess(text, key, false);
    }

    private static String vigenereProcess(String text, String key, boolean isEncrypt) {
        String normalizedKey = normalizeKey(key);
        StringBuilder result = new StringBuilder();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int pos = c - base;
                int shift = normalizedKey.charAt(keyIndex % normalizedKey.length()) - 'A';
                if (!isEncrypt) {
                    shift = -shift;
                }
                int newPos = (pos + shift + ALPHABET_SIZE) % ALPHABET_SIZE;
                result.append((char) (base + newPos));
                keyIndex++;
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String normalizeKey(String key) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        StringBuilder word = new StringBuilder();
        for (int i = 0; i < key.length(); i++) {
            char ch = Character.toUpperCase(key.charAt(i));
            if (ch >= 'A' && ch <= 'Z') {
                word.append(ch);
            }
        }
        if (word.length() == 0) {
            throw new IllegalArgumentException("Key word must contain at least one letter (A-Z)");
        }
        return word.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Cryptography Tool ===");
            System.out.println("1. Caesar Cipher");
            System.out.println("2. Vigenere Cipher");
            System.out.println("0. Exit");
            System.out.print("Choose an algorithm: ");

            String algoChoice = in.nextLine().trim();
            if (algoChoice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }
            if (!algoChoice.equals("1") && !algoChoice.equals("2")) {
                System.out.println("Invalid option. Please enter 1, 2, or 0.");
                continue;
            }

            System.out.print("Choose mode (1 - Encrypt, 2 - Decrypt): ");
            String modeChoice = in.nextLine().trim();
            if (!modeChoice.equals("1") && !modeChoice.equals("2")) {
                System.out.println("Invalid mode. Please enter 1 or 2.");
                continue;
            }
            boolean isEncrypt = modeChoice.equals("1");

            System.out.print("Enter your message: ");
            String message = in.nextLine();

            try {
                if (algoChoice.equals("1")) {
                    System.out.print("Enter shift value (integer key): ");
                    int shift = Integer.parseInt(in.nextLine().trim());
                    String output = isEncrypt ? caesarCrypt(message, shift) : caesarDecrypt(message, shift);
                    System.out.println((isEncrypt ? "Encrypted: " : "Decrypted: ") + output);
                } else {
                    System.out.print("Enter keyword: ");
                    String keyword = in.nextLine();
                    String output = isEncrypt ? vigenereCrypt(message, keyword) : vigenereDecrypt(message, keyword);
                    System.out.println((isEncrypt ? "Encrypted: " : "Decrypted: ") + output);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Shift value for Caesar cipher must be an integer.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        in.close();
    }
}
