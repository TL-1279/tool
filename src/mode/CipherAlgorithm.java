package mode;

public interface CipherAlgorithm {
     void generateKey() throws Exception;
     void loadkey(String keyText) throws Exception;
     String exportkey();
     String encrypt(String text) throws Exception;
     String decrypt(String text) throws Exception;
     boolean encryptFile(String source, String dest) throws Exception;
     boolean decryptFile(String source, String dest) throws Exception;
}