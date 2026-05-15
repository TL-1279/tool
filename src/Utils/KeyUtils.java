package Utils;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class KeyUtils {
    public static SecretKey generateAESKey(int size) throws Exception{
        KeyGenerator generator = KeyGenerator.getInstance("AES");
        generator.init(size);
        return generator.generateKey();
    }

    public static SecretKey generateDESKey() throws Exception{
        KeyGenerator generator = KeyGenerator.getInstance("DES");
        generator.init(56);
        return generator.generateKey();
    }
    public static SecretKey generateTripleDESKey() throws Exception{
        KeyGenerator generator = KeyGenerator.getInstance("DESede");
        generator.init(168);
        return generator.generateKey();
    }

    public static SecretKey generateBlowfishKey(int i) throws Exception{
        KeyGenerator generator = KeyGenerator.getInstance("Blowfish");
        generator.init(size);
        return generator.generateKey();
    }
    public static KeyPair generateRSAKey(int size) throws Exception{
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(size);
        return generator.generateKeyPair();
    }

    public static void saveKey(String path, SecretKey key) throws Exception{
        byte[] data = key.getEncoded();
        FileOutputStream fos = new FileOutputStream(path);
        fos.write(data);
        fos.close();
    }

    public static SecretKey loadKey(String path, String algorithm) throws Exception {
        byte[] data = Files.readAllBytes(Paths.get(path));
        return new SecretKeySpec(data,algorithm);
    }

    public static void savePublicKey(PublicKey key , String path) throws Exception{
        FileOutputStream fos = new FileOutputStream(path);
        fos.write(key.getEncoded());
        fos.close();
    }

    public static void savePrivateKey(PrivateKey key , String path) throws Exception{
        FileOutputStream fos = new FileOutputStream(path);
        fos.write(key.getEncoded());
        fos.close();
    }

    public static PublicKey loadPublicKey(String path) throws Exception{
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        X509EncodedKeySpec spec = new X509EncodedKeySpec(bytes);
        KeyFactory factory = KeyFactory.getInstance("RSA");
        return factory.generatePublic(spec);
    }

    public static PrivateKey loadPrivateKey(String path) throws Exception{
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(bytes);
        KeyFactory factory = KeyFactory.getInstance("RSA");
        return factory.generatePrivate(spec);
    }
}

