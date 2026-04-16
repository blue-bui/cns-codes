package SHA;
import java.security.*;
public class SHA1 {
    public static void main(String[] args) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        String text = "hello";
        byte[] hash = md.digest(text.getBytes());
        for(byte b : hash)
            System.out.print(String.format("%02X", b));
    }
}