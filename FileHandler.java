import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Saves records to a text file and reads them back
public class FileHandler {
    private final String fileName;

    public FileHandler(String fileName) {
        this.fileName = fileName;
    }

    public void save(List<LibraryItem> items) {
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            for (LibraryItem item : items) {
                out.println(item.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }

    public List<LibraryItem> load() {
        List<LibraryItem> items = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists()) {
            return items; // first run: nothing saved yet
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split("\\|");
                try {
                    int id = Integer.parseInt(p[1]);
                    if (p[0].equals("BOOK")) {
                        items.add(new Book(id, p[2], p[3]));
                    } else if (p[0].equals("MAGAZINE")) {
                        items.add(new Magazine(id, p[2], p[3]));
                    }
                } catch (InvalidInputException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("Skipped a damaged line: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load: " + e.getMessage());
        }
        return items;
    }
}
