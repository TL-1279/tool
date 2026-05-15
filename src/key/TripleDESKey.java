package key;

import Utils.KeyUtils;

import javax.crypto.SecretKey;

public class TripleDESKey {
    public void createTripleDESKey(){
        try{
            SecretKey key = KeyUtils.generateTripleDESKey();
            KeyUtils.saveKey("keys/triple_des.key", key);
            System.out.println("Triple DES key created");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
