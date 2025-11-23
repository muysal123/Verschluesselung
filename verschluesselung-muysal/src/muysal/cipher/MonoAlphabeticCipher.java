public class MonoAlphabeticCipher {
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
            this.secretAlphabet = alphabet;
        }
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


}
