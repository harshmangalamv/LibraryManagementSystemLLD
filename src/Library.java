import java.util.HashMap;
import java.util.Map;

public class Library {
    private final Map<String, Book> books;
    private final Map<String, User> users;

    public Library(){
        this.books = new HashMap<>();
        this.users = new HashMap<>();
    }

    public Map<String, Book> getBooks(){
        return this.books;
    }

    public void addBook(Book book) throws IllegalArgumentException{
        if(book == null || book.getBookId() == null) throw new IllegalArgumentException("book or bookId empty");

        if(books.containsKey(book.getBookId())) throw new IllegalArgumentException("Book with same bookId exists");

        books.put(book.getBookId(), book);
    }

    public Map<String, User> getUsers(){
        return this.users;
    }
}
