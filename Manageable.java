import java.util.List;

// Interface: lists the actions any manager class must provide
public interface Manageable {
    void add(LibraryItem item) throws InvalidInputException;
    List<LibraryItem> getAll();
    void update(int id, String title, String extra) throws InvalidInputException;
    void delete(int id) throws InvalidInputException;
    List<LibraryItem> search(String keyword);
}
