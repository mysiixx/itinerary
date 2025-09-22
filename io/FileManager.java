package io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FileManager {
    private final String FILE_PATH;
    private final String CSV_REGEX = ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)"; // Reads fields with quotes correctly instead of splitting them

    public FileManager(String filePath) {
        this.FILE_PATH = filePath;
    }
    
    public void createFile() {
        File dir = new File(this.FILE_PATH).getParentFile();
        if(dir != null && !dir.exists()) {
            dir.mkdirs();
        }

        if(!fileExists()) {
            File file = new File(this.FILE_PATH);

            try {
                file.createNewFile();
            } catch(IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Parses a CSV and List of Maps (header -> value).
    public List<Map<String, String>> readCSVFile() {
        List<Map<String, String>> fileContents = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(this.FILE_PATH))) {
            String line = reader.readLine();
            if(line == null) return fileContents;

            // Reads the headers into an array
            String[] headers = line.split(",");
            
            // Read the values into the Map
            while((line = reader.readLine()) != null) {
                String[] values = line.split(CSV_REGEX, -1);
                Map<String, String> valueMap = new HashMap<>();

                for(int i = 0; i < headers.length && i < values.length; i++) {
                    valueMap.put(headers[i].trim(), values[i].trim());
                }
                fileContents.add(valueMap);
            }
        } catch(IOException e) {
            System.out.println(e.getMessage());
        }

        return fileContents;
    }

    public List<String> readFile() {
        List<String> fileContents = new ArrayList<>();
        File file = new File(this.FILE_PATH);

        try (Scanner reader = new Scanner(file)) {
            while(reader.hasNextLine()) {
                fileContents.add(reader.nextLine().trim());
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

        return fileContents;
    }

    public void writeFile(List<String> lines) {
        if(!fileExists()) {
            createFile();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(this.FILE_PATH, false))) {
            for(String line : lines) {
                writer.println(line);
            }
        } catch (IOException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public boolean fileExists() {
        File file = new File(this.FILE_PATH);
        return file.exists();
    }
}