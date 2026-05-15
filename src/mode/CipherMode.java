package mode;

public enum CipherMode {
    ECB("ECB"),
    CBC("CBC"),
    CFB("CFB"),
    OFB("OFB"),
    CTR("CTR"),
    PCBC("PCBC");
    private final String mode;
        CipherMode(String mode){
            this.mode = mode;
    }
    public String getMode(){
            return this.mode;
    }
}
