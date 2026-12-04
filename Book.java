// Inheritance: Book is a LibraryItem
public class Book extends LibraryItem {
    private String author;

    public Book(int id, String title, String author) throws InvalidInputException {
        super(id, title);
        setExtra(author);
    }

    @Override
    public String getType() {
        return "BOOK";
    }

    @Override
    public String getExtra() {
        return author;
    }

    @Override
    public void setExtra(String author) throws InvalidInputException {
        this.author = checkText(author, "Author");
    }

    @Override
    public String getDetails() {
        return "Book     | ID: " + getId() + " | Title: " + getTitle() + " | Author: " + author;
    }
}
