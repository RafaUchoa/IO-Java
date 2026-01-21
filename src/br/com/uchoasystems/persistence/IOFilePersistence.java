package br.com.uchoasystems.persistence;

import java.io.*;
import java.util.ArrayList;
import java.util.stream.Stream;

public class IOFilePersistence implements FilePersistence{

    private final String currentDir = System.getProperty("user.dir");
    private final String storageDir = "/managedFiles/IO/";
    private final String fileName;

    public IOFilePersistence(String fileName) throws IOException {
        this.fileName = fileName;
        var file = new File(currentDir + storageDir);
        if(!file.exists() && !file.mkdirs()){
            throw new IOException("Erro ao criar o arquivo");
        }
        clearFile();
    }

    @Override
    public String write(String data) {
        try(
                var fileWriter = new FileWriter(currentDir + storageDir + fileName, true);
                var bufferedWrite = new BufferedWriter(fileWriter);
                var printWriter = new PrintWriter(bufferedWrite);
        ){
            printWriter.println(data);
        }
        catch (Exception ex){
            ex.printStackTrace();
        }

        return data;
    }

    @Override
    public boolean remove(String sentence) {
        var contentList = toListString();

        if(contentList.stream().noneMatch(c-> c.contains(sentence))) return false;

        clearFile();
        contentList.stream()
                .filter(c -> !c.contains(sentence))
                .forEach(this::write);
        return true;
    }

    private ArrayList<String> toListString() {
        var content = findAll();
        var contentList = new ArrayList<>(Stream.of(content.split(System.lineSeparator())).toList());
        return contentList;
    }

    @Override
    public String replace(String oldContent, String newContent) {
        var contentList = toListString();

        if (contentList.stream().noneMatch(c -> c.contains(oldContent))) return "";

        clearFile();
        contentList.stream()
                .map(c -> c.contains(oldContent) ? newContent : c)
                .forEach(this::write);
        return newContent;
    }

    @Override
    public String findAll() {
        var content = new StringBuilder();
        try(var reader = new BufferedReader(new FileReader(currentDir+storageDir+fileName))){
            String line;
            do{
                line = reader.readLine();
                if((line != null)) content.append(line)
                        .append(System.lineSeparator());
            }
            while (line != null);
        }
        catch (IOException ex){
            ex.printStackTrace();
        }
        return content.toString();
    }

    @Override
    public String findBy(String sentence) {
        String founded = "";

        try(var reader = new BufferedReader(new FileReader(currentDir+storageDir+fileName))){
           String line = reader.readLine();
           while (line != null){
               if (line.contains(sentence)){
                   founded = line;
                   break;
               }
               line = reader.readLine();
           }
        }catch (IOException ex){
            ex.printStackTrace();
        }
        return founded;
    }

    private void clearFile(){
        try (OutputStream outputStream = new FileOutputStream(currentDir + storageDir + fileName)){
            System.out.printf("Inicializando recursos: %s", currentDir + storageDir + fileName);
        }catch (IOException ex){
            ex.printStackTrace();
        }finally {

        }
    }

    private void createFile(){

    }
}
