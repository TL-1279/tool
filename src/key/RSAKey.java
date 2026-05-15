package key;

import Utils.KeyUtils;

import java.security.KeyPair;

public class RSAKey {
    public void createRSAKey(){
        try{
            KeyPair keyPair = KeyUtils.generateRSAKey(2048);
            KeyUtils.savePublicKey(keyPair.getPublic(),"keys/rsa_public.key");

            KeyUtils.savePrivateKey(keyPair.getPrivate(),"keys/rsa_private.key");
            System.out.println("RSA key created");
        }
         catch (Exception e){
            e.printStackTrace();
        }
    }
}
