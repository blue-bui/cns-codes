import javax.crypto.*;
import java.util.Base64;

public class AESExample {
    public static void main(String[] args) throws Exception {
        KeyGenerator kg = KeyGenerator.getInstance("AES");
        kg.init(128);
        SecretKey key = kg.generateKey();

        Cipher cipher = Cipher.getInstance("AES");

        String text = "Hello AES";

        cipher.init(Cipher.ENCRYPT_MODE, key);
        String enc = Base64.getEncoder().encodeToString(cipher.doFinal(text.getBytes()));
        System.out.println("Encrypted: " + enc);

        cipher.init(Cipher.DECRYPT_MODE, key);
        String dec = new String(cipher.doFinal(Base64.getDecoder().decode(enc)));
        System.out.println("Decrypted: " + dec);
    }
}