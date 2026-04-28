package Projet;

public class Xor implements Interface2 {
    public Xor() {
    }

    public String crypter(String text, int clé) {
        return this.Xorcipher(text, clé);
    }

    public String decrypter(String text, int clé) {
        return this.Xorcipher(text, clé);
    }

    private String Xorcipher(String text, int clé) {
        String ch = "";

        for(int i = 0; i < text.length(); ++i) {
            char c1 = text.charAt(i);
            char c2 = (char)(c1 ^ clé);
            ch = ch + c2;
        }

        return ch;
    }
}