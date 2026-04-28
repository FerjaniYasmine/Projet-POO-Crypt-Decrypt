package Projet;

public class Chiffre_de_Cesar implements Interface2 {
    public Chiffre_de_Cesar() {
    }

    public String crypter(String text, int shift) {
        return this.caesarCipher(text, shift);
    }

    public String decrypter(String text, int shift) {
        return this.caesarCipher(text, -shift);
    }

    private String caesarCipher(String text, int shift) {
        String ch = "";
        shift %= 26;

        for(int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                if (Character.isUpperCase(c)) {
                    ch = ch + (char)((c - 65 + shift + 26) % 26 + 65);
                } else {
                    ch = ch + (char)((c - 97 + shift + 26) % 26 + 97);
                }
            } else {
                ch = ch + c;
            }
        }

        return ch;
    }
}
