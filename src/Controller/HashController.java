package Controller;

import mode.hash.*;

public class HashController {
    private final MD5 md5;
    private final SHA1 sha1;
    private final SHA256 sha256;
    private final SHA512 sha512;
    private final SHA384 sha384;

    public HashController(){
        md5 = new MD5();
        sha1 = new SHA1();
        sha256 = new SHA256();
        sha384 = new SHA384();
        sha512 = new SHA512();
    }

    public String md5Text(String text) throws Exception{
        return md5.checkSum(text);
    }

    public String md5File(String path) throws Exception{
        return md5.hash(path);
    }

    public String sha1Text(String text) throws Exception{
        return sha1.hashText(text);
    }

    public String sha1File(String path) throws Exception{
        return sha1.hashFile(path);
    }

    public String sha256ext(String text) throws Exception{
        return sha256.hashText(text);
    }

    public String sha256File(String path) throws Exception{
        return sha256.hashFile(path);
    }

    public String sha512Text(String text) throws Exception{
        return sha512.hashText(text);
    }

    public String sha512File(String path) throws Exception{
        return sha512.hashFile(path);
    }

    public String sha384Text(String text) throws Exception{
        return sha384.hashText(text);
    }

    public String sha384File(String path) throws Exception{
        return sha384.hashFile(path);
    }
}
