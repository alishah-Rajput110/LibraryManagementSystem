// Abstract class: common parts of every item in the library
public abstract class LibraryItem {
    // Encapsulation: private fields, accessed through methods
    private final int id;
    private String title;

    public LibraryItem(int id, String title) throws InvalidInputException {
        if (id <= 0) {
            throw new InvalidInputException("ID must be a positive number.");
        }
        this.id = id;
        setTitle(title);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) throws InvalidInputException {
        this.title = checkText(title, "Title");
    }

    protected static String checkText(String value, String name) throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(name + " cannot be empty.");
        }
        if (value.contains("|")) {
            throw new InvalidInputException(name + " cannot contain the | symbol.");
        }
        return value.trim();
    }

    // Abstract methods: each child class must write its own version
    public abstract String getType();
    public abstract String getExtra();
    public abstract void setExtra(String extra) throws InvalidInputException;
    public abstract String getDetails();

    public String toFileString() {
        return getType() + "|" + id + "|" + title + "|" + getExtra();
    }
}
