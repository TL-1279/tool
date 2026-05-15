package mode.custom;

public class VigenereCipher {
    public String encrypt(String plainText, String key){
        StringBuilder result = new StringBuilder();
        key = key.toUpperCase();
        int keyIndex = 0;
        for(char c: plainText.toCharArray()){
            if(Character.isLetter(c)){
                char base = Character.isUpperCase(c)?'A':'a';
                int shift = key.charAt(keyIndex % key.length())-'A';
                char encrypted = (char)((c-base+ shift) % 26 + base);
                result.append(encrypted);
                keyIndex++;
            }
            else{
                result.append(c);
            }
        }
        return result.toString();
    }

    public String decrypt(String cipherText, String key){
        StringBuilder result = new StringBuilder();
        key = key.toUpperCase();
        int keyIndex = 0;
        for(char c: cipherText.toCharArray()){
            if(Character.isLetter(c)){
                char base = Character.isUpperCase(c)?'A':'a';
                int shift = key.charAt(keyIndex % key.length())-'A';
                char decrypted = (char)((c-base- shift+26) % 26 + base);
                result.append(decrypted);
                keyIndex++;
            }
            else{
                result.append(c);
            }
        }
        return result.toString();
    }

    public byte[] encrypt(byte[] data, byte[] key){
        byte[] result = new byte[data.length];
        for(int i = 0; i< data.length; i++){
            result[i] = (byte)(data[i]+ key[i% key.length]);
        }
        return result;
    }

    public byte[] decrypt(byte[] data, byte[] key){
        byte[] result = new byte[data.length];
        for(int i = 0; i< data.length; i++){
            result[i] = (byte)(data[i]- key[i% key.length]);
        }
        return result;
    }
}
