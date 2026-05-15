package mode.hash;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5 {
    public String checkSum(String input){
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes());
            BigInteger number = new BigInteger(1, messageDigest);
            String hash = number.toString(16);
            while (hash.length() < 32) {
                hash = "0" + hash;
            }
            return hash;
        }
        catch (NoSuchAlgorithmException e){
            throw new RuntimeException();
        }
    }
    public String hash(String file) throws Exception{
        MessageDigest digest = MessageDigest.getInstance("MD5");
        InputStream is= new BufferedInputStream(new FileInputStream(file));
        DigestInputStream dis = new DigestInputStream(is, digest);
        byte[] buffer = new byte[1024];
        int read;
        while((read = dis.read(buffer))!= -1){

        }
            BigInteger number = new BigInteger(1,dis.getMessageDigest().digest());
            dis.close();
            String hash = number.toString(16);
            while (hash.length()<32){
                hash = "0"+hash;
            }
            return hash;
    }
}
