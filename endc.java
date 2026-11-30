
import java.util.Scanner;

public class endc {

    static void encrypt(char[] password, int key) {
        for (int i = 0; i < password.length; i++) {
            password[i] = (char) (password[i] - key%26);
        }
    }

    static void decrypt(char[] password, int key) {
        for (int i = 0; i < password.length; i++) {
            password[i] = (char) (password[i] + key%26);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] password;
        int key = 0xFACA;

        System.out.print("Enter the password: ");
        password = sc.nextLine().toCharArray();

        System.out.println("Password = " + new String(password));

        encrypt(password, key);
        System.out.println("Encrypted value = " + new String(password));

        decrypt(password, key);
        System.out.println("Decrypted value = " + new String(password));

        sc.close();
    }
}
