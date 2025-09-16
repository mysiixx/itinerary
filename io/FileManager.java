package io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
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

    // Parses a CSV and returns a map from the given column name to a list of rows (header -> value).
    public Map<String, List<Map<String, String>>> readCSVFile(String column) {
        Map<String, List<Map<String, String>>> fileContents = new HashMap<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(this.FILE_PATH))) {
            String line = reader.readLine();
            if(line == null) return fileContents;

            // Reads the headers into an array & initializes the Map with given column
            String[] headers = line.split(",");
            fileContents.put(column, new ArrayList<>());
            
            // Read the values into the Map
            while((line = reader.readLine()) != null) {
                String[] values = line.split(CSV_REGEX, -1);
                Map<String, String> valueMap = new HashMap<>();

                for(int i = 0; i < headers.length && i < values.length; i++) {
                    valueMap.put(headers[i], values[i]);
                }
                fileContents.get(column).add(valueMap);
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

    public boolean fileExists(String fileName) {
        File file = new File(this.FILE_PATH + "/" + fileName);
        return file.exists();
    }
}