//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Projet;

public class Carré_de_Vigenere implements Interface3 {
    public Carré_de_Vigenere() {
    }

    public String crypter(String text, String cle) {
        return this.m1(text, cle);
    }

    public String decrypter(String text, String cle) {
        return this.m2(text, cle);
    }

    private String generateKey(String text, String cle) {
        String ch = "";
        int keyIndex = 0;

        for(int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                ch = ch + cle.charAt(keyIndex);
                keyIndex = (keyIndex + 1) % cle.length();
            } else {
                ch = ch + c;
            }
        }

        return ch;
    }

    private String m1(String text, String cle) {
        String key = this.generateKey(text, cle);
        String ch = "";

        for(int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                if (Character.isUpperCase(c)) {
                    int textIndex = c - 65;
                    int keyIndex = key.charAt(i) - 65;
                    ch = ch + (char)((textIndex + keyIndex) % 26 + 65);
                } else {
                    int textIndex = c - 97;
                    int keyIndex = key.charAt(i) - 97;
                    ch = ch + (char)((textIndex + keyIndex) % 26 + 97);
                }
            } else {
                ch = ch + c;
            }
        }

        return ch;
    }

    private String m2(String text, String cle) {
        String key = this.generateKey(text, cle);
        String ch = "";

        for(int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                if (Character.isUpperCase(c)) {
                    int textIndex = c - 65;
                    int keyIndex = key.charAt(i) - 65;
                    ch = ch + (char)((textIndex - keyIndex + 26) % 26 + 65);
                } else {
                    int textIndex = c - 97;
                    int keyIndex = key.charAt(i) - 97;
                    ch = ch + (char)((textIndex - keyIndex + 26) % 26 + 97);
                }
            } else {
                ch = ch + c;
            }
        }

        return ch;
    }
}
