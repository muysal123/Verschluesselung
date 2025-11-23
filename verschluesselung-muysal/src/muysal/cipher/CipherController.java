
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class CipherController implements ActionListener {
    private CipherView view;
    private CipherModel model;

    public CipherController() {
        this.view = new CipherView("Cipher", 400, 250, this);
        this.model = new CipherModel();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String actionCommand = e.getActionCommand();
        if (actionCommand.equals("encrypt")) {
            String areaContent = view.getTextAreaContent();
            String encryptedText = model.getCipher().encrypt(areaContent);
            view.setTextAreaContent(encryptedText);
            view.setLogFieldText("[Verschlüsselung] " + areaContent + " -> " + encryptedText);
        } else if (actionCommand.equals("decrypt")) {
            String areaContent = view.getTextAreaContent();
            String decryptedText = model.getCipher().decrypt(areaContent);
            view.setTextAreaContent(decryptedText);
            view.setLogFieldText("[Entschlüsselung] " + areaContent + " -> " + decryptedText);
        } else if (actionCommand.equals("selected")) {
            CipherMethod method = view.getSelectedEncryptionMethod();
            switch (method) {
                case NONE:
                    model.setCipher(new MonoAlphabeticCipher());
                    view.setLogFieldText("Keine Verschlüsselung");
                    break;
                case SUBSTITUTION: {
                    String input = null;
                    do {
                        input = JOptionPane.showInputDialog(view, "Bitte geben sie das Geheimalphabet ein");
                        if (input == null) {
                            return;
                        }
                    } while (!MonoAlphabeticCipher.isValidAlphabet(input));
                    model.setCipher(new SubstitutionCipher(input));
                    view.setLogFieldText("[Auswahl] " + model.getCipher().getDescription());
                    break;
                }
                case SHIFT: {
                    while (true) {
                        String input = JOptionPane.showInputDialog(view, "Geben sie die Shift-Azahl an");
                        if (input == null) {
                            return;
                        }

                        try {
                            int shiftValue = Integer.parseInt(input);
                            model.setCipher(new ShiftCipher(shiftValue));
                            view.setLogFieldText("[Auswahl] " + model.getCipher().getDescription());
                            return;
                        } catch (NumberFormatException err) {
                            continue;
                        }
                    }
                }
                default:
                    break;
            }
        }
    }
}
