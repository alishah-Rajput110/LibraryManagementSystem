import java.util.ArrayList;
import java.util.List;

// Implements the interface: add, view, update, delete, search
public class LibraryManager implements Manageable {
    private final FileHandler fileHandler;
    private final List<LibraryItem> items;

    public LibraryManager(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.items = fileHandler.load();
    }

    public boolean exists(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public LibraryItem findById(int id) throws InvalidInputException {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        throw new InvalidInputException("No record with ID " + id);
    }

    @Override
    public void add(LibraryItem item) throws InvalidInputException {
        if (exists(item.getId())) {
            throw new InvalidInputException("That ID already exists.");
        }
        items.add(item);
        fileHandler.save(items);
    }

    @Override
    public List<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    @Override
    public void update(int id, String title, String extra) throws InvalidInputException {
        LibraryItem item = findById(id);
        String oldTitle = item.getTitle();
        item.setTitle(title);
        try {
            item.setExtra(extra);
        } catch (InvalidInputException e) {
            item.setTitle(oldTitle); // undo, so nothing is half updated
            throw e;
        }
        fileHandler.save(items);
    }

    @Override
    public void delete(int id) throws InvalidInputException {
        items.remove(findById(id));
        fileHandler.save(items);
    }

    @Override
    public List<LibraryItem> search(String keyword) {
        List<LibraryItem> found = new ArrayList<>();
        String key = keyword.trim().toLowerCase();
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(key)
                    || String.valueOf(item.getId()).equals(key)) {
                found.add(item);
            }
        }
        return found;
    }
}
