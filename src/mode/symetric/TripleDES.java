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
import java.security.Key;
import java.security.SecureRandom;

public class TripleDES implements CipherAlgorithm {
    private SecretKey key;
    private Cipher cipher;
    private IvParameterSpec iv;
    private CipherMode mode;
    public TripleDES(CipherMode mode){
        this.mode = mode;
        new SecureRandom().nextBytes(new byte[8]);
        iv = new IvParameterSpec(new byte[8]);
    }

    @Override
    public void generateKey() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("DESede");
        keyGenerator.init(168);
        key = keyGenerator.generateKey();
    }

    @Override
    public void loadkey(String keyText) throws Exception {
        byte[] data = Base64Utils.decode(keyText);
        key = new SecretKeySpec(data, "DESede");
    }
    public String getTransformation() {
        if(mode == CipherMode.ECB){
            return "DESede/ECB/PKCS5Padding";
        }
        return "DESede/"+mode+"/PKCS5Padding";
    }

    @Override
    public String exportkey() {
        return Base64Utils.encode(key.getEncoded());
    }

    @Override
    public String encrypt(String text) throws Exception {
        cipher = Cipher.getInstance(getTransformation());
        if(mode == CipherMode.ECB){
            cipher.init(Cipher.ENCRYPT_MODE, key);
        }
        else{
            cipher.init(Cipher.ENCRYPT_MODE, key,iv);
        }
        byte[] encrypted = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
        return Base64Utils.encode(encrypted);
    }

    @Override
    public String decrypt(String text) throws Exception {
        cipher = Cipher.getInstance(getTransformation());
        if(mode == CipherMode.ECB){
            cipher.init(Cipher.DECRYPT_MODE, key);
        }
        else{
            cipher.init(Cipher.DECRYPT_MODE, key,iv);
        }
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
        cipher = Cipher.getInstance(getTransformation());
        if (mode == CipherMode.ECB) {
            cipher.init(cipherMode, key);
        } else {
            cipher.init(cipherMode, key, iv);
        }
        if (cipherMode == Cipher.ENCRYPT_MODE) {
            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(dest);
            CipherOutputStream cos = new CipherOutputStream(fos, cipher);
            byte[] buffer = new byte[1024];
            int read;
            while ((read = fis.read(buffer)) != -1) {
                cos.write(buffer, 0, read);
            }
            cos.close();
            fis.close();
            fos.close();
        } else {
            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(dest);
            CipherInputStream cis = new CipherInputStream(fis, cipher);
            byte[] buffer = new byte[1024];
            int read;
            while ((read = cis.read(buffer)) != -1) {
                fos.write(buffer, 0, read);
            }
            cis.close();
            fis.close();
            fos.close();
        }
    }
}
