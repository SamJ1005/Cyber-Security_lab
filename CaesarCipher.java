import java.util.Scanner;

public class CaesarCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char alp;
        int val;
        String Cipher = "";

        for (alp = 'A'; alp <= 'Z'; alp++) {
            val = alp - 'A';
            System.out.print(alp + "=" + val + " ");
        }

        System.out.print("\nEnter the Plaintext: ");
        String p = sc.nextLine().toUpperCase();
        System.out.print("Enter Key Value: ");
        int key = sc.nextInt();

        for (int i = 0; i < p.length(); i++) {
            char ch = p.charAt(i);
            int P = ch - 'A';
            int c = (P + key) % 26;
            char enChar = (char) (c + 'A');
            Cipher = Cipher + enChar;
        }

        System.out.println("Encrypted text:" + Cipher);
        String decryptText = "";

        for (int i = 0; i < Cipher.length(); i++) {
            char ch = Cipher.charAt(i);
            int c = ch - 'A';
            int d = (c - key + 26) % 26;
            char decrypt = (char) (d + 'A');
            decryptText = decryptText + decrypt;
        }

        System.out.println("Decrypted Text:" + decryptText);
        sc.close();
    }
}