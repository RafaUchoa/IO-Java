package br.com.uchoasystems.persistence;

import java.io.*;
import java.nio.ByteBuffer;

public class NIOFilePersistence implements FilePersistence{

    private final String currentDir = System.getProperty("user.dir");
    private final String storageDir = "/managedFiles/NIO/";
    private final String fileName;

    public NIOFilePersistence(String fileName) throws IOException {
        this.fileName = fileName;
        var file = new File(currentDir + storageDir);
        if(!file.exists() && !file.mkdirs()){
            throw new IOException("Erro ao criar o arquivo");
        }
        clearFile();
    }

    @Override
    public String write(String data) {
        try(var file = new RandomAccessFile(new File(currentDir + storageDir+fileName), "rw")){
            file.seek(file.length()); //Posição onde será escrito o novo dado, nesse caso no fim
            file.writeBytes(data);
            file.writeBytes(System.lineSeparator());

        }catch (IOException ex){
            ex.printStackTrace();
        }

        return data;
    }

    @Override
    public boolean remove(String sentence) {
        return false;
    }

    @Override
    public String replace(String oldContent, String newContent) {
        return "";
    }

    @Override
    public String findAll() {
        var content = new StringBuilder();
        try(
                var file = new RandomAccessFile(new File(currentDir + storageDir+fileName), "r");
                var channel = file.getChannel()
        ){
            var buffer = ByteBuffer.allocate(256); //256 bytes
            var bytesReader = channel.read(buffer);
            while (bytesReader != -1){
                buffer.flip();
                while (buffer.hasRemaining()){
                    content.append((char) buffer.get());
                }
                buffer.clear();
                bytesReader = channel.read(buffer);
            }

        }catch (IOException ex){
            ex.printStackTrace();
        }

        return content.toString();
    }

    @Override
    public String findBy(String sentence) {
        return "";
    }

    private void clearFile(){
        try (OutputStream outputStream = new FileOutputStream(currentDir + storageDir + fileName)){
            System.out.printf("Inicializando recursos: %s", currentDir + storageDir + fileName);
        }catch (IOException ex){
            ex.printStackTrace();
        }finally {

        }
    }
}
