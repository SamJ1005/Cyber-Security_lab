import java.util.Scanner;

public class PlayfairCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String alpha = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
        char[][] matrix = new char[5][5];
        int count = 0;

        System.out.print("Enter keyword: ");
        String keywd = sc.nextLine() + alpha;

        for (int i = 0; i < keywd.length() && count < 25; i++) {
            char ch = keywd.charAt(i);
            char cell = (ch == 'J') ? 'I' : ch;
            boolean isAlpha = false, found = false;
            for (int j = 0; j < 25; j++)
                if (alpha.charAt(j) == cell)
                    isAlpha = true;
            for (int r = 0; r < 5; r++)
                for (int c = 0; c < 5; c++)
                    if (matrix[r][c] == cell)
                        found = true;
            if (isAlpha && !found) {
                matrix[count / 5][count % 5] = cell;
                count++;
            }
        }

        System.out.println("\n5x5 Key Matrix:");
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                if (matrix[r][c] == 'I')
                    System.out.print("I/J ");
                else
                    System.out.print(matrix[r][c] + "   ");
            }
            System.out.println();
        }

        System.out.print("\nEnter plaintext: ");
        String plntxt = sc.nextLine();
        String text = "", pairtxt = "", encrypted = "", decrypted = "";

        for (int i = 0; i < plntxt.length(); i++) {
            char ch = plntxt.charAt(i);
            for (int j = 0; j < 26; j++)
                if (upper.charAt(j) == ch)
                    text += ch;
        }
        for (int i = 0; i < text.length();) {
            char a = text.charAt(i);
            if (i + 1 < text.length() && a != text.charAt(i + 1)) {
                pairtxt += "" + a + text.charAt(i + 1);
                i += 2;
            } else {
                pairtxt += "" + a + 'X';
                i++;
            }
        }

        for (int i = 0; i < pairtxt.length(); i += 2) {
            char fa = pairtxt.charAt(i), fb = pairtxt.charAt(i + 1);
            char a = (fa == 'J') ? 'I' : fa, b = (fb == 'J') ? 'I' : fb;
            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;
            for (int r = 0; r < 5; r++)
                for (int c = 0; c < 5; c++) {
                    if (matrix[r][c] == a) {
                        r1 = r;
                        c1 = c;
                    }
                    if (matrix[r][c] == b) {
                        r2 = r;
                        c2 = c;
                    }
                }
            if (r1 == r2)
                encrypted += "" + matrix[r1][(c1 + 1) % 5] + matrix[r2][(c2 + 1) % 5];
            else if (c1 == c2)
                encrypted += "" + matrix[(r1 + 1) % 5][c1] + matrix[(r2 + 1) % 5][c2];
            else
                encrypted += "" + matrix[r1][c2] + matrix[r2][c1];
        }

        for (int i = 0; i < encrypted.length(); i += 2) {
            char fa = encrypted.charAt(i), fb = encrypted.charAt(i + 1);
            char a = (fa == 'J') ? 'I' : fa, b = (fb == 'J') ? 'I' : fb;
            int r1 = 0, c1 = 0, r2 = 0, c2 = 0;
            for (int r = 0; r < 5; r++)
                for (int c = 0; c < 5; c++) {
                    if (matrix[r][c] == a) {
                        r1 = r;
                        c1 = c;
                    }
                    if (matrix[r][c] == b) {
                        r2 = r;
                        c2 = c;
                    }
                }
            if (r1 == r2)
                decrypted += "" + matrix[r1][(c1 + 4) % 5] + matrix[r2][(c2 + 4) % 5];
            else if (c1 == c2)
                decrypted += "" + matrix[(r1 + 4) % 5][c1] + matrix[(r2 + 4) % 5][c2];
            else
                decrypted += "" + matrix[r1][c2] + matrix[r2][c1];
        }

        System.out.println("\nPlain paired text: " + pairtxt);
        System.out.println("Encrypted text: " + encrypted);
        System.out.println("Decrypted text: " + decrypted);
        sc.close();
    }
}
