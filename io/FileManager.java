package io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileManager {
    private final String FILE_PATH;

    public FileManager(String filePath) {
        this.FILE_PATH = filePath;
    }
    
    public void createFile() {
        File dir = new File(this.FILE_PATH);
        if(!dir.exists()) {
            dir.mkdirs();
        }

        if(!fileExists(this.FILE_PATH)) {
            File file = new File(this.FILE_PATH);

            try {
                file.createNewFile();
            } catch(IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<String> readFile() {
        List<String> fileContents = new ArrayList<>();
        File file = new File(FILE_PATH);

        try (Scanner reader = new Scanner(file)) {
            while(reader.hasNextLine()) {
                fileContents.add(reader.nextLine().trim());
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

        return fileContents;
    }

    public boolean fileExists(String fileName) {
        File file = new File(this.FILE_PATH + "/" + fileName);
        return file.exists();
    }
}