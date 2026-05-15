package Controller;

import mode.CipherAlgorithm;

public class EncryptController {
    private CipherAlgorithm algorithm;
    public EncryptController(CipherAlgorithm algorithm){
        this.algorithm = algorithm;
    }
    public void setAlgorithm(CipherAlgorithm algorithm){
        this.algorithm = algorithm;
    }

    public void generateKey() throws Exception{
        algorithm.generateKey();
    }

    public void loadKey(String key) throws Exception{
        algorithm.loadkey(key);
    }

    public String exportKey(){
        return algorithm.exportkey();
    }

    public String encryptText(String text) throws Exception{
        return algorithm.encrypt(text);
    }
    public boolean encryptFile(String source, String dest) throws Exception{
        return algorithm.encryptFile(source, dest);
    }
}
