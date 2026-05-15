package mode.hash;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.DigestInputStream;
import java.security.MessageDigest;

public class SHA256 {
    public String checkSum(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] messageDigest = md.digest(input.getBytes());
        BigInteger number = new BigInteger(1, messageDigest);
        String hash = number.toString(16);
        while (hash.length() < 64) {
            hash = "0" + hash;
        }
        return hash;
    }

    public String hash(String File ) throws Exception{
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        InputStream is= new BufferedInputStream(new FileInputStream(File));
        DigestInputStream dis = new DigestInputStream(is, digest);
        byte[] buffer = new byte[1024];
        while(dis.read(buffer)!= -1){

        }
        BigInteger number = new BigInteger(1, dis.getMessageDigest().digest());
        dis.close();
        String hash = number.toString(16);
        while (hash.length()< 64){
            hash = "0"+ hash;
        }
        return hash;
    }

    public String hashText(String text) {
    }

    public String hashFile(String path) {
    }
}
