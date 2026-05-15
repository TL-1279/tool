package key;

import Utils.KeyUtils;

import javax.crypto.SecretKey;

public class BlowfishKey {
    public void createBlowfishKey(){
        try{
            SecretKey key = KeyUtils.generateBlowfishKey(128);
            KeyUtils.saveKey("keys/Blowfish.key", key);
            System.out.println("Blowfish key created");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
