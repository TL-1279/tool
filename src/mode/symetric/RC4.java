package mode.symetric;

import Utils.Base64Utils;
import mode.CipherAlgorithm;
import mode.CipherMode;

import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

public class RC4 implements CipherAlgorithm {
    private SecretKey key;
    private Cipher cipher;
    private IvParameterSpec iv;
    public RC4(CipherMode mode){
        new SecureRandom().nextBytes(new byte[8]);
        iv = new IvParameterSpec(new byte[8]);
    }

    @Override
    public void generateKey() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("RC4");
        keyGenerator.init(128);
        key = keyGenerator.generateKey();
    }

    @Override
    public void loadkey(String keyText) throws Exception {
        byte[] data = Base64Utils.decode(keyText);
        key = new SecretKeySpec(data, "RC4");
    }

    @Override
    public String exportkey() {
        return Base64Utils.encode(key.getEncoded());
    }

    @Override
    public String encrypt(String text) throws Exception {
        cipher = Cipher.getInstance("RC4");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encrypted = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
        return Base64Utils.encode(encrypted);
    }

    @Override
    public String decrypt(String text) throws Exception {
        cipher = Cipher.getInstance("RC4");
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decoded = Base64Utils.decode(text);
        byte[] decrypted = cipher.doFinal(decoded);
        return new String(decrypted, StandardCharsets.UTF_8);
    }

    @Override
    public boolean encryptFile(String source, String dest) throws Exception {
        processFile(Cipher.ENCRYPT_MODE, source, dest);
        return true;
    }

    @Override
    public boolean decryptFile(String source, String dest) throws Exception {
        processFile(Cipher.DECRYPT_MODE, source, dest);
        return true;
    }
    private void processFile(int cipherMode, String source, String dest) throws Exception {
        cipher = Cipher.getInstance("RC4");
        cipher.init(cipherMode, key);

        FileInputStream fis = new FileInputStream(source);
        FileOutputStream fos = new FileOutputStream(dest);
        byte[] buffer = new byte[1024];
        int read;
        while ((read = fis.read(buffer)) != -1) {
            byte[] output = cipher.update(buffer, 0, read);
            if (output != null) {
                fos.write(output);
            }
            fis.close();
            fos.close();
        }
    }
}
