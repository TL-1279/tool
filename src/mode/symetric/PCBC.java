package mode.symetric;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

public class PCBC {
    private SecretKey key;
    private Cipher cipher;
    private byte[] iv;
    public PCBC(){
        iv = new byte[16];
        new SecureRandom().nextBytes(iv);
    }
    public void generateKey()throws Exception{
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        key = keyGenerator.generateKey();
    }

    public String exportKey(){
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }

    public void loadKey(String keyText){
        byte[] data = Base64.getDecoder().decode(keyText);
        key = new SecretKeySpec(data, "AES");
    }
    public String encrypt(String text) throws Exception{
        byte[] plain= text.getBytes(StandardCharsets.UTF_8);
        plain = padding(plain);
        cipher = Cipher.getInstance("AES/ECB/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] previousCipher = iv;
        byte[] previousPlain = new byte[16];
        byte[] result = new byte[plain.length];
        for(int i = 0 ; i<plain.length; i+=16){
            byte[] block =Arrays.copyOfRange(plain,i,i+16);
            byte[] xored = xor(xor(block, previousPlain),previousCipher);
            byte[] encrypted = cipher.doFinal(xored);
            System.arraycopy(encrypted,0,result,i,16);
            previousCipher = encrypted;
            previousPlain = block;
        }
        return Base64.getEncoder().encodeToString(result);
    }

    public String decrypt(String text) throws Exception{
        byte[] encrypted = Base64.getDecoder().decode(text);
        cipher = Cipher.getInstance("AES/ECB/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] previousCipher = iv;
        byte[] previousPlain = new byte[16];
        byte[] result = new byte[encrypted.length];
        for(int i = 0 ; i<encrypted.length; i+=16){
            byte[] block = Arrays.copyOfRange(encrypted,i,i+16);
            byte[] decrypted = cipher.doFinal(block);
            byte[] plain = xor(xor(decrypted, previousPlain), previousCipher);
            System.arraycopy(plain,0,result,i,16);
            previousCipher = result;
            previousPlain = block;
        }
        return new String(result,StandardCharsets.UTF_8).trim();
    }

    private byte[] xor(byte[] a, byte[]b){
        byte[] out = new byte[a.length];
        for(int i = 0 ; i< a.length; i++){
            out[i] = (byte)(a[i]^b[i]);
        }
        return out;
    }

    private byte[] padding(byte[]data){
        int padding= 16-(data.length%16);
        byte[]out = Arrays.copyOf(data,data.length+padding);
        for(int i = data.length; i<out.length; i++){
            out[i] = (byte)padding;
        }
        return out;
    }
}
