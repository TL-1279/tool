package mode.custom;

import mode.symetric.ChaCha20;

public class CaesaCipher {
    private static final int SHIFT =3 ;
    public String encrypt(String plainText){
        StringBuilder result = new StringBuilder();
        for(char c: plainText.toCharArray()){
            if(Character.isUpperCase(c)){
                result.append((c-'a' + SHIFT) % 26+'a');
            }
            else{
                result.append(c);
            }
        }
        return result.toString();
    }
    public String decrypt(String cipherText) {
        StringBuilder result = new StringBuilder();
        for (char c : cipherText.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((c - 'A' + SHIFT + 26) % 26 + 'A');
            } else if (Character.isLowerCase(c)) {
                result.append((c - 'a' + SHIFT + 26) % 26 + 'a');
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public byte[]  encrypt(byte[] data){
        byte[] result = new byte[data.length];
        for(int i =0 ; i <data.length; i++){
            result[i] = (byte)(data[i]+ SHIFT);
        }
        return result;
    }

    public byte[] decrypt(byte[] data){
        byte[] result = new byte[data.length];
        for(int i =0 ; i <data.length; i++){
            result[i] = (byte)(data[i]- SHIFT);
        }
        return result;
    }
}
