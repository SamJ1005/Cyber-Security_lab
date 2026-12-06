import java.util.Scanner;

public class CaesarCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ", cipher = "", detxt = "";

        // for (int i = 0; i < 26; i++)
        // System.out.print(alpha.charAt(i) + "=" + i + " ");

        System.out.print("Enter the Plaintext: ");
        String txt = sc.nextLine();
        System.out.print("Enter Key Value: ");
        int key = sc.nextInt();

        for (int i = 0; i < txt.length(); i++) {
            char ch = txt.charAt(i);
            for (int j = 0; j < 26; j++) {
                if (alpha.charAt(j) == ch) {
                    cipher += alpha.charAt((j + key) % 26);
                    break;
                }
            }
        }
        System.out.println("Encrypted text:" + cipher);

        for (int i = 0; i < cipher.length(); i++) {
            char ch = cipher.charAt(i);
            for (int j = 0; j < 26; j++) {
                if (alpha.charAt(j) == ch) {
                    detxt += alpha.charAt((j - key + 26) % 26);
                    break;
                }
            }
        }
        System.out.println("Decrypted Text:" + detxt);
        sc.close();
    }
}
