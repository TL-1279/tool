package Controller;

import Utils.UtilsFile;

public class FileController {
    public String readTextFile(String path) throws Exception{
        return UtilsFile.readText(path);
    }
    public void writeTextFile(String path, String data) throws Exception{
        UtilsFile.writeText(path, data);
    }
    public byte[] readBinaryFile(String path) throws Exception{
        return UtilsFile.readBinary(path);
    }
    public void writeBinaryFile(String path, byte[] data)throws Exception{
        UtilsFile.writeBinary(path, data);
    }
}
