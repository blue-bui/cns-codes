import java.util.*;

public class HillCipherSimple {

    static int mod = 26;

    // Encrypt function
    static int[] encrypt(int[][] key, int[] msg) {
        int[] res = new int[2];

        for(int i = 0; i < 2; i++) {
            res[i] = (key[i][0]*msg[0] + key[i][1]*msg[1]) % mod;
        }

        return res;
    }

    // Decrypt function (you pass inverse key)
    static int[] decrypt(int[][] invKey, int[] cipher) {
        int[] res = new int[2];

        for(int i = 0; i < 2; i++) {
            res[i] = (invKey[i][0]*cipher[0] + invKey[i][1]*cipher[1]) % mod;
        }

        return res;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input message (2 letters only)
        System.out.print("Enter 2-letter message: ");
        String text = sc.next().toUpperCase();

        int[] msg = {text.charAt(0)-'A', text.charAt(1)-'A'};

        // Key matrix
        int[][] key = {{3, 3}, {2, 5}};

        // 🔴 YOU provide inverse manually here
        int[][] invKey = {{15, 17}, {20, 9}};  // inverse of above key

        // Encrypt
        int[] enc = encrypt(key, msg);

        System.out.print("Encrypted: ");
        for(int i : enc)
            System.out.print((char)(i + 'A'));

        // Decrypt
        int[] dec = decrypt(invKey, enc);

        System.out.print("\nDecrypted: ");
        for(int i : dec)
            System.out.print((char)(i + 'A'));
    }
}