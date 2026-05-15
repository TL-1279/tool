package key;

import Utils.KeyUtils;

import javax.crypto.SecretKey;

public class DESKey {
    public void createDESKey(){
        try{
            SecretKey key = KeyUtils.generateDESKey();
            KeyUtils.saveKey("keys/des.key", key);
            System.out.println("DES key created");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
