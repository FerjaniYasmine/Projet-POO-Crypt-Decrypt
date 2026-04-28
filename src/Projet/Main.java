//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Projet;

import java.awt.Component;
import javax.swing.Icon;
import javax.swing.JOptionPane;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Object[] options = new Object[]{"Alphabet réversible", "Chiffre de Cesar", "Xor", "Carré de Vigenere"};
        Object[] options1 = new Object[]{"Crypter", "Décrypter"};
        Object[] options2 = new Object[]{"Oui", "Non"};
        Interface1 ar = new Alphabet_reversible();
        Chiffre_de_Cesar cs = new Chiffre_de_Cesar();
        Xor xor = new Xor();
        Carré_de_Vigenere cdv = new Carré_de_Vigenere();

        while(true) {
            int reponse1 = JOptionPane.showOptionDialog((Component)null, "Quel opération Voulez vous faire ?", "Cryptage-Décryptage", -1, 1, (Icon)null, options1, options1[0]);
            if (reponse1 == 0) {
                String ch = JOptionPane.showInputDialog("Veuillez entrer le texte à Crypter :");
                if (ch == null || ch.isEmpty()) {
                    JOptionPane.showMessageDialog((Component)null, "Aucun texte saisi. L'opération est annulée.");
                    return;
                }

                int reponse = JOptionPane.showOptionDialog((Component)null, "Quel algorithme Voulez-vous choisir ?", "Cryptage", -1, 1, (Icon)null, options, options[0]);
                switch (reponse) {
                    case 0:
                        JOptionPane.showMessageDialog((Component)null, ar.crypter(ch));
                        int reponse2 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                        if (reponse2 != 0) {
                            return;
                        }
                        break;
                    case 1:
                        String op = JOptionPane.showInputDialog("Donner la clé à crypter avec :");

                        try {
                            Integer.parseInt(op);
                            int op1 = Integer.parseInt(op);
                            JOptionPane.showMessageDialog((Component)null, cs.crypter(ch, op1));
                            int reponse3 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                            if (reponse3 != 0) {
                                return;
                            }
                            break;
                        } catch (NumberFormatException var18) {
                            JOptionPane.showMessageDialog((Component)null, "vous n'avez pas passé un entier");
                            int reponse4 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                            if (reponse4 == 0) {
                                break;
                            }

                            return;
                        }
                    case 2:
                        op = JOptionPane.showInputDialog("Donner la clé à crypter avec :");

                        try {
                            Integer.parseInt(op);
                            int op1 = Integer.parseInt(op);
                            JOptionPane.showMessageDialog((Component)null, xor.crypter(ch, op1));
                            int reponse3 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                            if (reponse3 != 0) {
                                return;
                            }
                            break;
                        } catch (NumberFormatException var17) {
                            JOptionPane.showMessageDialog((Component)null, "vous n'avez pas passé un entier");
                            int reponse4 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                            if (reponse4 == 0) {
                                break;
                            }

                            return;
                        }
                    case 3:
                        op = JOptionPane.showInputDialog("Donner la clé a crypter avec :");
                        JOptionPane.showMessageDialog((Component)null, cdv.crypter(ch, op));
                        int reponse4 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                        if (reponse4 != 0) {
                            return;
                        }
                        break;
                    default:
                        JOptionPane.showMessageDialog((Component)null, "Aucune option choisie.");
                }
            } else {
                if (reponse1 != 1) {
                    return;
                }

                String ch = JOptionPane.showInputDialog("Veuillez entrer le texte à Décrypter :");
                if (ch != null && !ch.isEmpty()) {
                    int reponse = JOptionPane.showOptionDialog((Component)null, "Quel algorithme Voulez-vous choisir ?", "Décryptage", -1, 1, (Icon)null, options, options[0]);
                    switch (reponse) {
                        case 0:
                            JOptionPane.showMessageDialog((Component)null, ar.decrypter(ch));
                            int reponse5 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                            if (reponse5 != 0) {
                                return;
                            }
                            break;
                        case 1:
                            String op = JOptionPane.showInputDialog("Donner la clé à décrypter avec :");

                            try {
                                Integer.parseInt(op);
                                int op1 = Integer.parseInt(op);
                                JOptionPane.showMessageDialog((Component)null, cs.decrypter(ch, op1));
                                int reponse3 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                                if (reponse3 != 0) {
                                    return;
                                }
                                break;
                            } catch (NumberFormatException var16) {
                                JOptionPane.showMessageDialog((Component)null, "vous n'avez pas passé un entier");
                                int reponse4 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                                if (reponse4 == 0) {
                                    break;
                                }

                                return;
                            }
                        case 2:
                            op = JOptionPane.showInputDialog("Donner la clé à décrypter avec :");

                            try {
                                Integer.parseInt(op);
                                int op1 = Integer.parseInt(op);
                                JOptionPane.showMessageDialog((Component)null, xor.decrypter(ch, op1));
                                int reponse3 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                                if (reponse3 != 0) {
                                    return;
                                }
                                break;
                            } catch (NumberFormatException var15) {
                                JOptionPane.showMessageDialog((Component)null, "vous n'avez pas passé un entier");
                                int reponse4 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                                if (reponse4 == 0) {
                                    break;
                                }

                                return;
                            }
                        case 3:
                            op = JOptionPane.showInputDialog("Donner la clé à décrypter avec :");
                            JOptionPane.showMessageDialog((Component)null, cdv.decrypter(ch, op));
                            int reponse4 = JOptionPane.showOptionDialog((Component)null, "Voulez-Vous répéter ?", "Replay", -1, 1, (Icon)null, options2, options2[0]);
                            if (reponse4 != 0) {
                                return;
                            }
                            break;
                        default:
                            JOptionPane.showMessageDialog((Component)null, "Aucune option choisie.");
                    }
                }
            }
        }
    }
}
