import javax.crypto.*;
import java.util.Base64;
import java.util.Scanner;

public class DESExample {
    public static void main(String[] args) throws Exception {
        KeyGenerator kg = KeyGenerator.getInstance("DES");
        SecretKey key = kg.generateKey();

        Cipher cipher = Cipher.getInstance("DES");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] enc = cipher.doFinal(text.getBytes());
        String encrypted = Base64.getEncoder().encodeToString(enc);

        System.out.println("Encrypted: " + encrypted);

        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] dec = cipher.doFinal(Base64.getDecoder().decode(encrypted));

        System.out.println("Decrypted: " + new String(dec));
    }
}