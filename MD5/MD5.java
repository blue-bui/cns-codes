package MD5;
import java.security.*;
public class MD5 {
public static void main(String[] args) throws Exception {
    MessageDigest md=MessageDigest.getInstance("MD5");
    String text="hello world";
    byte[] hash=md.digest(text.getBytes());
    for(byte b:hash){
        System.out.print(String.format("%02X",b));
    }
}
}
