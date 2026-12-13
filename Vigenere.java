import java.util.Scanner;

public class Vigenere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String text = "", cipher = "", detxt = "", newKey = "";

        System.out.print("\nEnter the Plaintext: ");
        String plntxt = sc.nextLine();

        System.out.print("Enter Key: ");
        String key = sc.nextLine();

        for (int i = 0; i < plntxt.length(); i++) {
            char ch = plntxt.charAt(i);
            boolean isAlpha = false;
            for (int j = 0; j < 26; j++)
                if (alpha.charAt(j) == ch)
                    isAlpha = true;
            if (isAlpha)
                text += ch;
        }

        for (int i = 0; i < text.length(); i++) {
            newKey += key.charAt(i % key.length());
        }

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            char k = newKey.charAt(i);

            for (int j = 0; j < 26; j++) {
                if (alpha.charAt(j) == ch) {
                    for (int l = 0; l < 26; l++) {
                        if (alpha.charAt(l) == k) {
                            cipher += alpha.charAt((j + l) % 26);
                            break;
                        }
                    }
                    break;
                }
            }
        }

        System.out.println("Encrypted text: " + cipher);

        for (int i = 0; i < cipher.length(); i++) {
            char ch = cipher.charAt(i);
            char k = newKey.charAt(i);

            for (int j = 0; j < 26; j++) {
                if (alpha.charAt(j) == ch) {
                    for (int l = 0; l < 26; l++) {
                        if (alpha.charAt(l) == k) {
                            detxt += alpha.charAt((j - l + 26) % 26);
                            break;
                        }
                    }
                    break;
                }
            }
        }

        System.out.println("Decrypted Text: " + detxt);
        sc.close();
    }
}
