import java.util.Scanner;

public class HillCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        System.out.print("Enter 9-letter key (for 3x3 matrix): ");
        String key = sc.nextLine();
        if (key.length() != 9) {
            System.out.println("Invalid key! Key must be exactly 9 letters for 3x3 matrix.");
            sc.close();
            return;
        }

        int[][] mtx = new int[3][3];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 26; j++)
                if (alpha.charAt(j) == key.charAt(i))
                    mtx[i / 3][i % 3] = j;
        }

        // Determinant |K| mod 26
        int det = mtx[0][0] * (mtx[1][1] * mtx[2][2] - mtx[1][2] * mtx[2][1])
                - mtx[0][1] * (mtx[1][0] * mtx[2][2] - mtx[1][2] * mtx[2][0])
                + mtx[0][2] * (mtx[1][0] * mtx[2][1] - mtx[1][1] * mtx[2][0]);
        det = (det % 26 + 26) % 26;

        // Modular inverse of |K| mod 26
        int detInv = -1;
        for (int x = 1; x < 26; x++)
            if ((det * x) % 26 == 1)
                detInv = x;

        // if (detInv == -1) {
        //     System.out.println("Invalid key! Determinant (" + det + ") has no inverse mod 26.");
        //     sc.close();
        //     return;
        // }

        // Adjugate matrix Adj(K) and K^-1 = (1/|K|) * Adj(K) mod 26
        int[][] adj = new int[3][3];
        adj[0][0] = mtx[1][1] * mtx[2][2] - mtx[1][2] * mtx[2][1];
        adj[0][1] = -(mtx[0][1] * mtx[2][2] - mtx[0][2] * mtx[2][1]);
        adj[0][2] = mtx[0][1] * mtx[1][2] - mtx[0][2] * mtx[1][1];
        adj[1][0] = -(mtx[1][0] * mtx[2][2] - mtx[1][2] * mtx[2][0]);
        adj[1][1] = mtx[0][0] * mtx[2][2] - mtx[0][2] * mtx[2][0];
        adj[1][2] = -(mtx[0][0] * mtx[1][2] - mtx[0][2] * mtx[1][0]);
        adj[2][0] = mtx[1][0] * mtx[2][1] - mtx[1][1] * mtx[2][0];
        adj[2][1] = -(mtx[0][0] * mtx[2][1] - mtx[0][1] * mtx[2][0]);
        adj[2][2] = mtx[0][0] * mtx[1][1] - mtx[0][1] * mtx[1][0];

        int[][] Kinv = new int[3][3];
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++) {
                int val = (detInv * adj[r][c]) % 26;
                if (val < 0) val += 26;
                Kinv[r][c] = val;
            }

        System.out.print("Enter plaintext: ");
        String text = sc.nextLine();
        // for (int i = 0; i < text.length(); i++)
        //     for (int j = 0; j < 26; j++)
        //         if (alpha.charAt(j) == text.charAt(i))
        //             clean += text.charAt(i);
        while (text.length() % 3 != 0) text += 'X';

        String encrypted = "", decrypted = "";
        // Encryption: C = (K * P) % 26
        for (int i = 0; i < text.length(); i += 3) {
            int[] P = new int[3];
            for (int r = 0; r < 3; r++)
                for (int j = 0; j < 26; j++)
                    if (alpha.charAt(j) == text.charAt(i + r)) P[r] = j;

            for (int r = 0; r < 3; r++) {
                int sum = 0;
                for (int c = 0; c < 3; c++)
                    sum += mtx[r][c] * P[c];
                encrypted += alpha.charAt(sum % 26);
            }
        }

        // Decryption: P = (K^-1 * C) % 26
        for (int i = 0; i < encrypted.length(); i += 3) {
            int[] C = new int[3];
            for (int r = 0; r < 3; r++)
                for (int j = 0; j < 26; j++)
                    if (alpha.charAt(j) == encrypted.charAt(i + r)) C[r] = j;
            
            for (int r = 0; r < 3; r++) {
                int sum = 0;
                for (int c = 0; c < 3; c++)
                    sum += Kinv[r][c] * C[c];
                decrypted += alpha.charAt(sum % 26);
            }
        }

        System.out.println("\nPlain text: " + text);
        System.out.println("Encrypted text: " + encrypted );
        System.out.println("Decrypted text: " + decrypted );
        sc.close();
    }
}
