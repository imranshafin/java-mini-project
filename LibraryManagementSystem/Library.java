import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;

public class Library {
    private HashMap<String, Book> inventory = new HashMap<>();
    private HashMap<String, Member> members = new HashMap<>();

    public void addBook(Book book) {
        inventory.put(book.getId(), book);
        logOperation("Book added: " + book);
    }

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
        logOperation("Member added: " + member);
    }

    public void issueBook(String bookId, String memberId) throws BookNotAvailableException {
        Book book = inventory.get(bookId);
        Member member = members.get(memberId);

        if (book == null)
            throw new BookNotAvailableException("Book not found in inventory.");
        if (book.isIssued())
            throw new BookNotAvailableException("Book is already issued.");
        if (member == null)
            throw new BookNotAvailableException("Member not found.");

        book.setIssued(true);
        member.borrowBook(bookId);

        logOperation("Book issued: " + bookId + " to " + memberId);
    }

    public void returnBook(String bookId, String memberId, int daysLate) throws InvalidReturnException {
        Book book = inventory.get(bookId);
        Member member = members.get(memberId);

        if (book == null || member == null || !member.getBorrowedBookIds().contains(bookId)) {
            throw new InvalidReturnException("Invalid return operation!");
        }

        book.setIssued(false);
        member.returnBook(bookId);

        int fine = daysLate * 2;
        logOperation("Book returned: " + bookId + " by " + memberId + " | Late fee: ₹" + fine);
        System.out.println("Book returned successfully! Late fee: ₹" + fine);
    }

    public void showInventory() {
        System.out.println("\n📚 Library Inventory:");
        for (Book b : inventory.values()) {
            System.out.println(b);
        }
    }

    public void logOperation(String message) {
        try (FileWriter fw = new FileWriter("library_log.txt", true)) {
            fw.write(LocalDateTime.now() + " - " + message + "\n");
        } catch (IOException e) {
            System.out.println("Error writing to log file: " + e.getMessage());
        }
    }
}
