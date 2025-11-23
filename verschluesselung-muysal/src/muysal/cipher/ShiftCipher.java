public class ShiftCipher extends MonoAlphabeticCipher {
    private int shiftValue;

    public ShiftCipher(int shiftValue) {
        setShiftValue(shiftValue);
    }

    public void setShiftValue(int shiftValue) {
        this.shiftValue = shiftValue;

        String alphabet = "";
        for(int i = 0; i < ALPHABET.length() ; ++i) {
            alphabet += (char) (ALPHABET.charAt(i) + shiftValue);
        }

        setSecretAlphabet(alphabet);
    }

    @Override
    public String getDescription() {
        return "Verschiebung(" + shiftValue + ")";
    }
}
