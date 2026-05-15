package mode.symetric;

import Utils.Base64Utils;
import mode.CipherAlgorithm;
import mode.CipherMode;

import javax.crypto.*;
import javax.crypto.spec.ChaCha20ParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

public class ChaCha20 implements CipherAlgorithm {
    private SecretKey key;
    private Cipher cipher;
    private CipherMode mode;
    public ChaCha20(CipherMode mode){
        this.mode = mode;
        new SecureRandom().nextBytes(new byte[12]);
    }

    @Override
    public void generateKey() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("ChaCha20");
        keyGenerator.init(256);
        key = keyGenerator.generateKey();
    }

    @Override
    public void loadkey(String keyText) throws Exception {
        byte[] data = Base64Utils.decode(keyText);
        key = new SecretKeySpec(data, "ChaCha20");
    }

    @Override
    public String exportkey() {
        return Base64Utils.encode(key.getEncoded());
    }

    @Override
    public String encrypt(String text) throws Exception {
        cipher = Cipher.getInstance("ChaCha20");
        ChaCha20ParameterSpec spec= new ChaCha20ParameterSpec(new byte[12], 1);
            cipher.init(Cipher.ENCRYPT_MODE, key, spec);

        byte[] encrypted = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
        return Base64Utils.encode(encrypted);
    }

    @Override
    public String decrypt(String text) throws Exception {
        cipher = Cipher.getInstance("ChaCha20");
        ChaCha20ParameterSpec spec= new ChaCha20ParameterSpec(new byte[12], 1);
        cipher.init(Cipher.DECRYPT_MODE, key, spec);
        byte[] decoded = Base64Utils.decode(text);
        byte[] decrypted = cipher.doFinal(decoded);
        return new String(decrypted, StandardCharsets.UTF_8);
    }

    @Override
    public boolean encryptFile(String source, String dest) throws Exception {
        return true;
    }

    @Override
    public boolean decryptFile(String source, String dest) throws Exception {
        return true;
    }

}
