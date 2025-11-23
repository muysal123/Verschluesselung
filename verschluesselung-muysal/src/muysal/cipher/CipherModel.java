public class CipherModel {
    private MonoAlphabeticCipher cipher;

    public CipherModel() {
        cipher = new MonoAlphabeticCipher();
    }

    public MonoAlphabeticCipher getCipher() {
        return cipher;
    }

    public void setCipher(MonoAlphabeticCipher cipher) {
        if (cipher == null) throw new IllegalArgumentException("Cipher cannot be null");
        this.cipher = cipher;
    }
}
