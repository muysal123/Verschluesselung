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

}
