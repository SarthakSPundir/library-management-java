import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CatalogLoader {
    public static int loadBooks(Library library, String filename) {
        int loaded = 0;
        try (BufferedReader reader = Files.newBufferedReader(Path.of(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) {
                    System.err.println("Skipping invalid row: " + line);
                    continue;
                }
                try {
                    if (library.addItem(new Book(parts[1], parts[2], parts[0], Integer.parseInt(parts[3])))) {
                        loaded++;
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Skipping invalid row: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Could not read " + filename + ": " + e.getMessage());
        }
        return loaded;
    }
}
