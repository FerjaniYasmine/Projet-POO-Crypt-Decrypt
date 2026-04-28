//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Projet;

public class Alphabet_reversible implements Interface1 {
    public Alphabet_reversible() {
    }

    public String crypter(String text) {
        return this.reverseAlphabet(text);
    }

    public String decrypter(String text) {
        return this.reverseAlphabet(text);
    }

    private String reverseAlphabet(String text) {
        String ch = "";

        for(int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                if (Character.isUpperCase(c)) {
                    ch = ch + (char)(90 - (c - 65));
                } else {
                    ch = ch + (char)(122 - (c - 97));
                }
            } else {
                ch = ch + c;
            }
        }

        return ch;
    }
}
