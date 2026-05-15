package Utils;

import java.text.Normalizer;

public class VietnameseNormalizer {
    public static String normalizer(String text){
        if (text == null) {

            return "";
        }
        return Normalizer.normalize(text,Normalizer.Form.NFC);
    }
}
