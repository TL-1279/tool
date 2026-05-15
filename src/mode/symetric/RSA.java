package mode.symetric;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class RSA {
    private Cipher cipher;
    private PublicKey publicKey;
    private PrivateKey privateKey;

    public void generateKey() throws Exception{
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("Controller.asymmetric.RSA");
        keyPairGenerator.initialize(2048);
        KeyPair keyPair = keyPairGenerator.generateKeyPair();
        publicKey = keyPair.getPublic();
        privateKey = keyPair.getPrivate();

    }

    public String encrypt(String text) throws Exception{
        cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encrypted = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encrypted);
    }

    public String decrypt(String text) throws Exception{
        cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] data = Base64.getDecoder().decode(text);
        return new String(cipher.doFinal(data), StandardCharsets.UTF_8);
    }

    public String exportPublicKey(){
        return Base64.getEncoder().encodeToString(publicKey.getEncoded());
    }
    public String exportPrivateKey(){
        return Base64.getEncoder().encodeToString(privateKey.getEncoded());
    }

    public void loadPublicKey(String keyText) throws Exception{
        byte[] data = Base64.getDecoder().decode(keyText);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(data);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        publicKey= keyFactory.generatePublic(spec);
    }
}
