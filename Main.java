import java.util.HashMap;
import java.util.Map;
abstract class LibraryItem {
    protected int itemId;
    protected String title;
    protected String author;
    protected boolean available = true;

    public LibraryItem(int itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowItem(int days) {
        if (!available) {
            throw new IllegalStateException("Item is already borrowed.");
        }
        available = false;
        System.out.println(title + " borrowed for " + days + " days.");
    }

    public void returnItem(int lateDays) {
        available = true;
        if (lateDays > 0) {
            int fine = calculateFine(lateDays);
            System.out.println(title + " returned late. Fine: Rs. " + fine);
        } else {
            System.out.println(title + " returned on time.");
        }
    }

    protected int calculateFine(int lateDays) {
        return lateDays * 10;
    }

    public abstract void showDetails();
}
class Book extends LibraryItem {
    private int pageCount;

    public Book(int itemId, String title, String author, int pageCount) {
        super(itemId, title, author);
        this.pageCount = pageCount;
    }

    public int getPageCount() {
        return pageCount;
    }

    @Override
    public void showDetails() {
        System.out.println("Book: " + title + " by " + author + " | Pages: " + pageCount);
    }
}

interface Playable {
    void play();
}

class AudioBook extends LibraryItem implements Playable {
    private int durationMinutes;

    public AudioBook(int itemId, String title, String author, int durationMinutes) {
        super(itemId, title, author);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public void play() {
        System.out.println("Playing audiobook: " + title + " (" + durationMinutes + " mins)");
    }

    @Override
    public void showDetails() {
        System.out.println("Audiobook: " + title + " by " + author + " | Duration: " + durationMinutes + " mins");
    }
}
class EMagazine extends LibraryItem {
    private int issueNumber;

    public EMagazine(int itemId, String title, String author, int issueNumber) {
        super(itemId, title, author);
        this.issueNumber = issueNumber;
    }

    public void archiveIssue() {
        System.out.println("Archiving issue #" + issueNumber + " of " + title);
    }

    @Override
    public void showDetails() {
        System.out.println("E-Magazine: " + title + " by " + author + " | Issue: " + issueNumber);
    }
}
class LibraryManager {
    private Map<Integer, LibraryItem> items = new HashMap<>();

    public void addItem(LibraryItem item) {
        items.put(item.itemId, item);
    }

    public void borrowItem(int itemId, int days) {
        LibraryItem item = items.get(itemId);
        if (item != null) {
            item.borrowItem(days);
        } else {
            System.out.println("Item not found.");
        }
    }

    public void returnItem(int itemId, int lateDays) {
        LibraryItem item = items.get(itemId);
        if (item != null) {
            item.returnItem(lateDays);
        } else {
            System.out.println("Item not found.");
        }
    }

    public void searchByType(Class<?> type) {
        for (LibraryItem item : items.values()) {
            if (type.isInstance(item)) {
                item.showDetails();
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();

        Book b1 = new Book(1, "Java Basics", "John Doe", 250);
        AudioBook a1 = new AudioBook(2, "Learn Java Audio", "Jane Smith", 120);
        EMagazine m1 = new EMagazine(3, "Tech Monthly", "Editor", 42);

        manager.addItem(b1);
        manager.addItem(a1);
        manager.addItem(m1);

        System.out.println("\n\t All Books ");
        manager.searchByType(Book.class);

        System.out.println("\n\t Borrowing and Returning ");
        manager.borrowItem(1, 7);
        manager.returnItem(1, 2);

        System.out.println("\n\t Audiobook Demo ");
        a1.play();

        System.out.println("\n\t Archiving E-Magazine ");
        m1.archiveIssue();
    }
}
