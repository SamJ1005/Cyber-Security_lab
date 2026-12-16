import java.util.Scanner;

public class HillCipher {
    static int mod26(int x) {
        x %= 26;
        if (x < 0) {
            return x + 26;
        }
        return x;
    }

    static int cofactor(int[][] m, int r, int c) {
        int r1 = (r + 1) % 3, r2 = (r + 2) % 3;
        int c1 = (c + 1) % 3, c2 = (c + 2) % 3;
        return m[r1][c1] * m[r2][c2] - m[r1][c2] * m[r2][c1];
    }

    static String process(int[][] m, String text, String alpha) {
        String out = "";
        for (int i = 0; i < text.length(); i += 3) {
            int[] vec = new int[3];
            for (int r = 0; r < 3; r++) {
                for (int j = 0; j < 26; j++) {
                    if (alpha.charAt(j) == text.charAt(i + r)) {
                        vec[r] = j;
                    }
                }
            }
            
            for (int r = 0; r < 3; r++) {
                int sum = 0;
                for (int c = 0; c < 3; c++) {
                    sum += m[r][c] * vec[c];
                }
                out += alpha.charAt(sum % 26);
            }
        }
        return out;
    }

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
            for (int j = 0; j < 26; j++) {
                if (alpha.charAt(j) == key.charAt(i)) {
                    mtx[i / 3][i % 3] = j;
                }
            }
        }

        int det = mod26(mtx[0][0] * cofactor(mtx, 0, 0)
                      + mtx[0][1] * cofactor(mtx, 0, 1)
                      + mtx[0][2] * cofactor(mtx, 0, 2));

        int detInv = -1;
        for (int x = 1; x < 26; x++) {
            if ((det * x) % 26 == 1) {
                detInv = x;
            }
        }

        if (detInv == -1) {
            System.out.println("Invalid key! Determinant (" + det + ") has no inverse mod 26.");
            sc.close();
            return;
        }

        int[][] Kinv = new int[3][3];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Kinv[r][c] = mod26(detInv * cofactor(mtx, c, r));
            }
        }

        System.out.print("Enter plaintext: ");
        String text = sc.nextLine();
        while (text.length() % 3 != 0) {
            text += 'X';
        }

        String encrypted = process(mtx, text, alpha);
        String decrypted = process(Kinv, encrypted, alpha);

        System.out.println("\nPlain text: " + text);
        System.out.println("Encrypted text: " + encrypted);
        System.out.println("Decrypted text: " + decrypted);
        sc.close();
    }
}

// import java.util.Scanner;

// public class HillCipher {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

//         System.out.print("Enter 9-letter key (for 3x3 matrix): ");
//         String key = sc.nextLine();
//         if (key.length() != 9) {
//             System.out.println("Invalid key! Key must be exactly 9 letters for 3x3 matrix.");
//             sc.close();
//             return;
//         }

//         int[][] mtx = new int[3][3];
//         for (int i = 0; i < 9; i++) {
//             for (int j = 0; j < 26; j++){
//                 if (alpha.charAt(j) == key.charAt(i)){
//                     mtx[i / 3][i % 3] = j;
//                 }
//             }
//         }

//         // Determinant |K| mod 26
//         int det = mtx[0][0] * (mtx[1][1] * mtx[2][2] - mtx[1][2] * mtx[2][1])
//                 - mtx[0][1] * (mtx[1][0] * mtx[2][2] - mtx[1][2] * mtx[2][0])
//                 + mtx[0][2] * (mtx[1][0] * mtx[2][1] - mtx[1][1] * mtx[2][0]);
//         det = (det % 26 + 26) % 26;

//         // Modular inverse of |K| mod 26
//         int detInv = -1;
//         for (int x = 1; x < 26; x++){
//             if ((det * x) % 26 == 1) {
//                 detInv = x;
//             }
//         }

//         if (detInv == -1) {
//             System.out.println("Invalid key! Determinant (" + det + ") has no inverse mod 26.");
//             sc.close();
//             return;
//         }

//         // Cofactor matrix Cof(K) and K^-1 = (1/|K|) * Cof(K)^T mod 26
//         int[][] cof = new int[3][3];
//         cof[0][0] = mtx[1][1] * mtx[2][2] - mtx[1][2] * mtx[2][1];
//         cof[0][1] = -(mtx[1][0] * mtx[2][2] - mtx[1][2] * mtx[2][0]);
//         cof[0][2] = mtx[1][0] * mtx[2][1] - mtx[1][1] * mtx[2][0];
//         cof[1][0] = -(mtx[0][1] * mtx[2][2] - mtx[0][2] * mtx[2][1]);
//         cof[1][1] = mtx[0][0] * mtx[2][2] - mtx[0][2] * mtx[2][0];
//         cof[1][2] = -(mtx[0][0] * mtx[2][1] - mtx[0][1] * mtx[2][0]);
//         cof[2][0] = mtx[0][1] * mtx[1][2] - mtx[0][2] * mtx[1][1];
//         cof[2][1] = -(mtx[0][0] * mtx[1][2] - mtx[0][2] * mtx[1][0]);
//         cof[2][2] = mtx[0][0] * mtx[1][1] - mtx[0][1] * mtx[1][0];

//         int[][] Kinv = new int[3][3];
//         for (int r = 0; r < 3; r++){
//             for (int c = 0; c < 3; c++) {
//                 int val = (detInv * cof[c][r]) % 26;
//                 if (val < 0) {
//                     val += 26;
//                 }
//                 Kinv[r][c] = val;
//             }
//         }

//         System.out.print("Enter plaintext: ");
//         String text = sc.nextLine();
//         while (text.length() % 3 != 0) { 
//             text += 'X';
//         }

//         String encrypted = "", decrypted = "";
//         // Encryption: C = (K * P) % 26
//         for (int i = 0; i < text.length(); i += 3) {
//             int[] P = new int[3];
//             for (int r = 0; r < 3; r++){
//                 for (int j = 0; j < 26; j++) {
//                     if (alpha.charAt(j) == text.charAt(i + r)) {
//                         P[r] = j;
//                     }
//                 }
//             }

//             for (int r = 0; r < 3; r++) {
//                 int sum = 0;
//                 for (int c = 0; c < 3; c++)
//                     sum += mtx[r][c] * P[c];
//                 encrypted += alpha.charAt(sum % 26);
//             }
//         }

//         // Decryption: P = (K^-1 * C) % 26
//         for (int i = 0; i < encrypted.length(); i += 3) {
//             int[] C = new int[3];
//             for (int r = 0; r < 3; r++) {
//                 for (int j = 0; j < 26; j++) { 
//                     if (alpha.charAt(j) == encrypted.charAt(i + r)) {
//                         C[r] = j;
//                     }
//                 }
//             }
            
//             for (int r = 0; r < 3; r++) {
//                 int sum = 0;
//                 for (int c = 0; c < 3; c++)
//                     sum += Kinv[r][c] * C[c];
//                 decrypted += alpha.charAt(sum % 26);
//             }
//         }

//         System.out.println("\nPlain text: " + text);
//         System.out.println("Encrypted text: " + encrypted );
//         System.out.println("Decrypted text: " + decrypted );
//         sc.close();
//     }
// }
