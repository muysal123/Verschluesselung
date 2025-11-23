public class MonoAlphabeticCipher {
        protected final String ALPHABET = "abcdefghijklmnopqrstuvwxyzäöüß";
        private String secretAlphabet;

        public MonoAlphabeticCipher() {
            this.secretAlphabet = ALPHABET;
        }

        public String getSecretAlphabet() {
            return secretAlphabet;
        }

    protected void setSecretAlphabet(String alphabet) {
        if (alphabet == null) {
            throw new IllegalArgumentException("The alphabet cannot be null");
        } else if (!isValidAlphabet(alphabet)) {
            throw new IllegalArgumentException("The alphabet is not valid");
        }

        this.secretAlphabet = alphabet;
    }

    public String encrypt(String text) {
        if (text == null) throw new IllegalArgumentException("Text cannot be null");
        String encryptedStr = "";
        String formattedText = text.toLowerCase();
        for (int i = 0; i < formattedText.length(); ++i) {
            char c = formattedText.charAt(i);
            int index = ALPHABET.indexOf(c);
            encryptedStr += (index != -1) ? secretAlphabet.charAt(index) : c;
        }
        return encryptedStr;
    }

    public String decrypt(String text) {
        if (text == null) throw new IllegalArgumentException("Text cannot be null");
        String decryptedStr = "";
        String formattedText = text.toLowerCase();
        for (int i = 0; i < formattedText.length(); ++i) {
            char c = formattedText.charAt(i);
            int index = secretAlphabet.indexOf(c);
            decryptedStr += (index != -1) ? ALPHABET.charAt(index) : c;
        }
        return decryptedStr;
    }
    public String getDescription() {
            return "Keine Verschlüsselung";
    }
    public static boolean isValidAlphabet(String alphabet) {
        if (alphabet == null || alphabet.length() != 30) {
            return false;
        }

        int seen = 0;

        for (int i = 0; i < alphabet.length(); ++i) {
            char c = alphabet.charAt(i);
            int alphabetIndex = alphabet.indexOf(c);

            int wasSeen = seen & 1 << alphabetIndex;
            if (wasSeen >= 1) {
                return false;
            }

            seen |= 1 << alphabetIndex;
        }

        return true;
    }

}
