package key;

import Utils.KeyUtils;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class AESKey {
    public void createAESKey(){
        try{
            SecretKey key = KeyUtils.generateAESKey(128);
            KeyUtils.saveKey("keys/aes.key", key);
            System.out.println("AES key created");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

}
