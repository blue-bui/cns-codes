public class Caesar {
    public static String encrypt(String s, int key) {
        String res = "";
        for(char c : s.toCharArray()) {
            if(Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                c = (char)((c - base + key) % 26 + base);
            }
            res += c;
        }
        return res;
    }

    public static String decrypt(String s, int key) {
        return encrypt(s, 26 - key);
    }

    public static void main(String[] args) {
        String text = "Hello";
        int key = 3;

        String enc = encrypt(text, key);
        System.out.println(enc);
        System.out.println(decrypt(enc, key));
    }
}