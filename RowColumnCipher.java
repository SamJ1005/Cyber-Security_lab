import java.util.Scanner;

public class RowColumnCipher {
    static int charPos(String set, char ch) {
        for (int i = 0; i < set.length(); i++) {
            if (set.charAt(i) == ch)
                return i;
        }
        return -1;
    }

    static int[] getColOrder(String key, String set) {
        int cols = key.length();
        int[] keyVals = new int[cols];
        for (int c = 0; c < cols; c++) {
            keyVals[c] = charPos(set, key.charAt(c));
        }

        int[] colOrder = new int[cols];
        boolean[] used = new boolean[cols];
        for (int k = 0; k < cols; k++) {
            int minVal = 50, minIdx = 0;
            for (int c = 0; c < cols; c++) {
                if (!used[c] && keyVals[c] < minVal) {
                    minVal = keyVals[c];
                    minIdx = c;
                }
            }
            used[minIdx] = true;
            colOrder[k] = minIdx;
        }
        return colOrder;
    }

    // static void printMatrix(char[][] grid, String key) {
    //     int rows = grid.length;
    //     int cols = key.length();
    //     System.out.println("\nKey:");
    //     for (int c = 0; c < cols; c++) {
    //         System.out.print(key.charAt(c) + "  ");
    //     }
    //     System.out.println("\n----------------------");
    //     for (int r = 0; r < rows; r++) {
    //         for (int c = 0; c < cols; c++) {
    //             System.out.print(grid[r][c] + "  ");
    //         }
    //         System.out.println();
    //     }
    // }

    static String encrypt(char[][] grid, int[] colOrder) {
        String encrypted = "";
        for (int k = 0; k < colOrder.length; k++) {
            int c = colOrder[k];
            String colChars = "";
            for (int r = 0; r < grid.length; r++) {
                colChars += grid[r][c];
            }
            System.out.print("\nColumn " + (k + 1) + ": " + colChars);
            encrypted += colChars;
        }
        return encrypted;
    }

    static String decrypt(String encrypted, int rows, int cols, int[] colOrder) {
        char[][] decGrid = new char[rows][cols];
        int idx = 0;
        for (int k = 0; k < cols; k++) {
            int c = colOrder[k];
            for (int r = 0; r < rows; r++) {
                decGrid[r][c] = encrypted.charAt(idx);
                idx++;
            }
        }
        String decrypted = "";
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                decrypted += decGrid[r][c];
            }
        }
        return decrypted;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String set = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        System.out.print("Enter plaintext: ");
        String raw = sc.nextLine(), text = "";
        for (int i = 0; i < raw.length(); i++) {
            if (raw.charAt(i) != ' ')
                text += raw.charAt(i);
        }

        System.out.print("Enter key (letters or numbers): ");
        String key = sc.nextLine();

        int cols = key.length();
        int rows = (text.length() + (cols - 1)) / cols;
        
        while (text.length() < rows * cols) {
            text += 'X';
        }

        char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows * cols; i++) {
            grid[i / cols][i % cols] = text.charAt(i);
        }

        int[] colOrder = getColOrder(key, set);
        // printMatrix(grid, key);
        String encrypted = encrypt(grid, colOrder);
        String decrypted = decrypt(encrypted, rows, cols, colOrder);

        System.out.println("\n\nPrepared: " + text);
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);

        sc.close();
    }
}
