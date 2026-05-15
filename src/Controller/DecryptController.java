package Controller;

import mode.CipherAlgorithm;

public class DecryptController {
    private CipherAlgorithm algorithm;
    public DecryptController (CipherAlgorithm algorithm){
        this.algorithm = algorithm;
    }
    public void setAlgorithm(CipherAlgorithm algorithm){
        this.algorithm = algorithm;
    }
    public String decryptText(String text ) throws Exception{
        return algorithm.decrypt(text);
    }
    public boolean devryptFile(String source, String dest) throws Exception{
        return algorithm.decryptFile(source,dest);
    }
}
