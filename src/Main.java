import java.util.Scanner;

public class Main {
    static final int ALPHABET_SIZE = 26;

    public static String crypt(String text, String key) {
        return process(text, key, true);
    }

    public static String decrypt(String text, String key) {
        return process(text, key, false);
    }

    private static String process(String text, String key, boolean isEncrypt) {
        String normalizedKey = normalizeKey(key);
        StringBuilder result = new StringBuilder();
        int keyIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetter(c) && ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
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
        StringBuilder word = new StringBuilder();
        for (int i = 0; i < key.length(); i++) {
            char ch = Character.toUpperCase(key.charAt(i));
            if (ch >= 'A' && ch <= 'Z') {
                word.append(ch);
            }
        }
        if (word.length() == 0) {
            throw new IllegalArgumentException("Key word must be in range of A-Z");
        }
        return word.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your word");
        String word = in.nextLine();
        System.out.println("Enter your key word");
        String keyWord = in.nextLine();

        String encrypted = crypt(word, keyWord);
        String decrypted = decrypt(encrypted, keyWord);

        System.out.println("Encrypted:   " + encrypted);
        System.out.println("Decrypted:   " + decrypted);
    }
}
