import java.util.Scanner;

public class RailFence {
    static int nextDir(int row, int dir, int rails) {
        if (rails <= 1)
            return 0;
        else if (row == 0)
            return 1;
        else if (row == rails - 1)
            return -1;
        
        return dir;
    }

    static char[][] buildRail(String text, int rails) {
        int len = text.length();
        char[][] rail = new char[rails][len];
        int row = 0, dir = 1;
        for (int i = 0; i < len; i++) {
            rail[row][i] = text.charAt(i);
            dir = nextDir(row, dir, rails);
            row += dir;
        }
        return rail;
    }

    static void printMatrix(char[][] rail) {
        System.out.println("\nRail Fence Matrix:");
        for (int r = 0; r < rail.length; r++) {
            for (int c = 0; c < rail[r].length; c++) {
                if (rail[r][c] != '\0')
                    System.out.print(rail[r][c] + " ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }

    static String encrypt(char[][] rail) {
        String encrypted = "";
        for (int r = 0; r < rail.length; r++) {
            String rowChars = "";
            for (int c = 0; c < rail[r].length; c++) {
                if (rail[r][c] != '\0')
                    rowChars += rail[r][c];
            }
            System.out.print("\nRow " + r + ": " + rowChars);
            encrypted += rowChars;
        }
        return encrypted;
    }

    static String decrypt(String encrypted, int rails) {
        int len = encrypted.length();
        char[][] rail = new char[rails][len];
        int row = 0, dir = 1, idx = 0;

        for (int i = 0; i < len; i++) {
            rail[row][i] = '*';
            dir = nextDir(row, dir, rails);
            row += dir;
        }
        for (int r = 0; r < rails; r++) {
            for (int c = 0; c < len; c++) {
                if (rail[r][c] == '*') {
                    rail[r][c] = encrypted.charAt(idx);
                    idx++;
                }
            }
        }

        String decrypted = "";
        row = 0;
        dir = 1;
        for (int i = 0; i < len; i++) {
            decrypted += rail[row][i];
            dir = nextDir(row, dir, rails);
            row += dir;
        }
        return decrypted;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter plaintext: ");
        String rawtxt = sc.nextLine(), text = "";
        for (int i = 0; i < rawtxt.length(); i++) {
            if (rawtxt.charAt(i) != ' ')
                text += rawtxt.charAt(i);
        }
        System.out.print("Enter number of rails(depth): ");
        int rails = sc.nextInt();

        char[][] rail = buildRail(text, rails);
        printMatrix(rail);
        String encrypted = encrypt(rail);
        String decrypted = decrypt(encrypted, rails);

        System.out.println("\nEncrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);

        sc.close();
    }
}

// 3D positioning
// import java.util.Scanner;
//
// public class RailFence {
//     static int[] railRows(int rails, int len) {
//         int[] pos = new int[len];
//         int row = 0, dir = 1;
//         for (int i = 0; i < len; i++) {
//             pos[i] = row;
//             if (rails > 1) {
//                 if (row == 0) {
//                     dir = 1;
//                 } else if (row == rails - 1) {
//                     dir = -1;
//                 }
//                 row += dir;
//             }
//         }
//         return pos;
//     }
//
//     // static void printGrid(String text, int[] pos, int rails) {
//     //     System.out.println("\nRail Fence Grid (Rows x Columns):");
//     //     for (int r = 0; r < rails; r++) {
//     //         for (int i = 0; i < text.length(); i++) {
//     //             if (pos[i] == r) {
//     //                 System.out.print(text.charAt(i) + " ");
//     //             } else {
//     //                 System.out.print(". ");
//     //             }
//     //         }
//     //         System.out.println();
//     //     }
//     // }
//
//     static String encrypt(String text, int[] pos, int rails) {
//         String encrypted = "";
//         for (int r = 0; r < rails; r++) {
//             String rowChars = "";
//             for (int i = 0; i < text.length(); i++) {
//                 if (pos[i] == r) {
//                     rowChars += text.charAt(i);
//                 }
//             }
//             System.out.println("Row " + r + ": " + rowChars);
//             encrypted += rowChars;
//         }
//         return encrypted;
//     }
//
//     static String decrypt(String encrypted, int[] pos, int rails) {
//         int len = encrypted.length();
//         char[] dec = new char[len];
//         int idx = 0;
//         for (int r = 0; r < rails; r++) {
//             for (int i = 0; i < len; i++) {
//                 if (pos[i] == r) {
//                     dec[i] = encrypted.charAt(idx);
//                     idx++;
//                 }
//             }
//         }
//         String decrypted = "";
//         for (int i = 0; i < len; i++) {
//             decrypted += dec[i];
//         }
//         return decrypted;
//     }
//
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//
//         System.out.print("Enter plaintext: ");
//         String rawtxt = sc.nextLine(), text = "";
//         for (int i = 0; i < rawtxt.length(); i++) {
//             if (rawtxt.charAt(i) != ' ') {
//                 text += rawtxt.charAt(i);
//             }
//         }
//         System.out.print("Enter number of rails(depth): ");
//         int rails = sc.nextInt();
//
//         int[] pos = railRows(rails, text.length());
//         // printGrid(text, pos, rails);
//
//         String encrypted = encrypt(text, pos, rails);
//         String decrypted = decrypt(encrypted, pos, rails);
//         System.out.println("\nEncrypted: " + encrypted);
//         System.out.println("Decrypted: " + decrypted);
//
//         sc.close();
//     }
// }
