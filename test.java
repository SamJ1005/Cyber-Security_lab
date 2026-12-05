
import java.util.Scanner;

public class CaesarCipher {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter plaintext (CAPITAL LETTERS): ");
        String text = sc.nextLine();

        System.out.print("Enter key: ");
        int key = sc.nextInt();

        key = key % 26;

        String encrypted = "";
        String decrypted = "";

        // Encryption
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                int p = ch - 'A';
                int c = (p + key) % 26;
                encrypted = encrypted + (char)(c + 'A');
            } else {
                encrypted = encrypted + ch;
            }
        }

        // Decryption
        for (int i = 0; i < encrypted.length(); i++) {
            char ch = encrypted.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                int c = ch - 'A';
                int p = (c - key) % 26;

                if (p < 0)
                    p = p + 26;

                decrypted = decrypted + (char)(p + 'A');
            } else {
                decrypted = decrypted + ch;
            }
        }

        System.out.println("Encrypted text = " + encrypted);
        System.out.println("Decrypted text = " + decrypted);

        sc.close();
    }
}
