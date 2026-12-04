// Inheritance: Magazine is also a LibraryItem
public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int id, String title, String issue) throws InvalidInputException {
        super(id, title);
        setExtra(issue);
    }

    @Override
    public String getType() {
        return "MAGAZINE";
    }

    @Override
    public String getExtra() {
        return String.valueOf(issueNumber);
    }

    @Override
    public void setExtra(String issue) throws InvalidInputException {
        try {
            int number = Integer.parseInt(issue.trim());
            if (number <= 0) {
                throw new InvalidInputException("Issue number must be positive.");
            }
            this.issueNumber = number;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Issue number must be a whole number.");
        }
    }

    @Override
    public String getDetails() {
        return "Magazine | ID: " + getId() + " | Title: " + getTitle() + " | Issue: " + issueNumber;
    }
}
