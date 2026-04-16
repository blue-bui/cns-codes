package Substitution;
public class Substitution {
    static String a = "abcdefghijklmnopqrstuvwxyz";
    static String b = "zyxwvutsrqponmlkjihgfedcba";

    public static String encrypt(String s) {
        String res = "";
        for(char c : s.toCharArray()) {
            int i = a.indexOf(c);
            res += (i != -1) ? b.charAt(i) : c;
        }
        return res;
    }

    public static String decrypt(String s) {
        String res = "";
        for(char c : s.toCharArray()) {
            int i = b.indexOf(c);
            res += (i != -1) ? a.charAt(i) : c;
        }
        return res;
    }
    public static void main(String args[])
    {
        String text = "hello";
        String enc = encrypt(text);
        System.out.println(enc);
        System.out.println(decrypt(enc));
    }
}