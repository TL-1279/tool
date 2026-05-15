package Utils;

import java.util.Base64;

public class Base64Utils {
    public static String encode(byte[] data){
        return Base64.getEncoder().encodeToString(data);
    }

    public static byte[] decode(String text){
        return Base64.getDecoder().decode(text);
    }

    public String encodeString(String text){
        return Base64.getEncoder().encodeToString(text.getBytes());
    }

    public static String decodeToString(String text){
        byte[] decode = Base64.getDecoder().decode(text);
        return new String(decode);
    }
}
