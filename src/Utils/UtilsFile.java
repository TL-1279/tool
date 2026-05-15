package Utils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class UtilsFile {
    public static String readText(String path ) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path));
        StringBuilder builder = new StringBuilder();
        String line;
        while((line = br.readLine())!= null){
            builder.append(line).append("\n");
        }
        br.close();
        return builder.toString();
    }

    public static void writeText(String path, String data) throws IOException{
        BufferedWriter bw= new BufferedWriter(new FileWriter(path));
        bw.write(data);
        bw.close();
    }

    public static byte[] readBinary(String path) throws IOException {
        return Files.readAllBytes(Paths.get(path));
    }

    public static void writeBinary(String path, byte[] data)throws IOException {
        FileOutputStream fos = new FileOutputStream(path);
        fos.write(data);
        fos.flush();
        fos.close();
    }

    public static boolean fileExists(String path){
        File file = new File(path);
        return file.exists();
    }

    public static long getFileSize(String path){
        File file = new File(path);
        return file.length();
    }

    public static String getFileExtension(String path){
        int lastIndex = path.lastIndexOf(".");
        if(lastIndex == -1){
            return "";
        }
        return path.substring(lastIndex + 1);
    }

    public static void copyFile(String source, String target) throws IOException{
        FileInputStream fis= new FileInputStream(source);
        FileOutputStream fos = new FileOutputStream(target);
        byte[] buffer = new byte[4096];
        int read;
        while((read = fis.read(buffer))!= -1){
            fos.write(buffer,0, read);
        }
        fis.close();
        fos.close();
    }

    public static void deleteFile(String path){
         File file = new File(path);
         if(file.exists()){
             file.delete();
         }
    }
}
