public class SubstitutionCipher extends MonoAlphabeticCipher {
    public SubstitutionCipher(String secretAlphabet) {
        setSecretAlphabet(secretAlphabet);
    }

    @Override
    public String getDescription() {
        return "Substitution";
    }

    @Override
    protected void setSecretAlphabet(String alphabet) {
        super.setSecretAlphabet(alphabet);
    }
}
