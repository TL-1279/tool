package mode.hash;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.DigestInputStream;
import java.security.MessageDigest;

public class SHA512 {
    public String checkSum(String input) throws Exception{
        MessageDigest md = MessageDigest.getInstance("SHA-512");
        byte[] messageDigest = md.digest(input.getBytes());
        BigInteger number = new BigInteger(1, messageDigest);
        String hash = number.toString(16);
        while(hash.length()<128){
            hash ="0" + hash;
        }
        return hash;
    }

    public String hash(String file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-512");
        InputStream is = new BufferedInputStream(new FileInputStream(file));
        DigestInputStream dis = new DigestInputStream(is, digest);
        byte[] buffer = new byte[2024];
        while (dis.read(buffer) != -1) {

        }
        BigInteger number = new BigInteger(1, dis.getMessageDigest().digest());
        dis.close();
        String hash = number.toString(16);
        while (hash.length() < 128) {
            hash = "0" + hash;
        }
        return hash;
    }

    public String hashFile(String path) {
    }

    public String hashText(String text) {
    }
}
