
import java.awt.BorderLayout;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class CipherView extends JFrame {
    private JComboBox<String> cipherComboBox;
    private JTextArea inputArea;
    private JTextField logField;
    private JButton encryptButton;
    private JButton decryptButton;

    public CipherView(String title, int windowWidth, int windowHeight, CipherController controller) {
        super(title);
        setSize(windowWidth, windowHeight);
        setLocationRelativeTo(null);

        cipherComboBox = new JComboBox<>(
                new String[] { "Verfahren auswählen", "Subsitutions-Verschlüsselung", "Caeser-Verschlüsselung" });
        inputArea = new JTextArea();
        logField = new JTextField();
        encryptButton = new JButton("Verschlüsseln");
        decryptButton = new JButton("Entschlüsseln");

        cipherComboBox.addActionListener(controller);
        cipherComboBox.setActionCommand("selected");

        encryptButton.setFocusable(false);
        decryptButton.setFocusable(false);

        encryptButton.addActionListener(controller);
        decryptButton.addActionListener(controller);
        encryptButton.setActionCommand("encrypt");
        decryptButton.setActionCommand("decrypt");

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(encryptButton);
        buttonPanel.add(decryptButton);

        add(cipherComboBox, BorderLayout.PAGE_START);
        add(logField, BorderLayout.PAGE_END);
        add(buttonPanel, BorderLayout.LINE_END);
        add(inputArea, BorderLayout.CENTER);
        setVisible(true);
    }

    public void setLogFieldText(String text) {
        logField.setText(text);
    }

    public String getTextAreaContent() {
        return inputArea.getText();
    }

    public void setTextAreaContent(String text) {
        inputArea.setText(text);
    }

    public CipherMethod getSelectedEncryptionMethod() {
        return CipherMethod.values()[cipherComboBox.getSelectedIndex()];
    }

}
