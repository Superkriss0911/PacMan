package prosjekt.filLagring;

import java.io.IOException; // Import IOException to handle errors
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileHandler {
    
    private Path path = Path.of("data", "Highscores.txt");

    public void lagFilHvisMangler(Double yPos, Double xPos) throws IOException{
        if (!Files.exists(path)) {
            Files.createFile(path);
            String content = (yPos + " " + xPos);
            Files.writeString(path, content); 
        }
    }

    public void save(Double yPos, Double xPos) throws IOException {

        String content = (yPos + " " + xPos);
        Files.writeString(path, content, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
    }

    public String load() throws IOException {
        
        String content = Files.readString(path, StandardCharsets.UTF_8);
        return content;

    }

}