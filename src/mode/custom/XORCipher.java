package mode.custom;

public class XORCipher {
    public String encrypt(String plainText, String key){
        StringBuilder result = new StringBuilder();
        for(int i =0 ; i < plainText.length(); i++){
            char textChar = plainText.charAt(i);
            char keyChar = key.charAt(i% key.length());
            char encryptChar = (char)(textChar ^ keyChar);
            result.append(encryptChar);
        }
        return result.toString();
    }

    public String decrypt(String cipherText, String key){
        return encrypt(cipherText, key);
    }

    public byte[] encrypt(byte[] data, byte[] key){
        byte[] result = new byte[data.length];
        for(int i =0 ; i <data.length; i++){
            result[i] = (byte)(data[i]^key[ i % key.length]);
        }
        return result;
    }
    public byte[] decrypt(byte[] data, byte[] key){
        return encrypt(data, key);
    }
}
