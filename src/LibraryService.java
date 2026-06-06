import java.util.List;
import java.util.Map;

public class LibraryService {
    private final Library library;
    private static final int MAX_BORROW_LIMIT = 3;

    public LibraryService(Library library){
        this.library = library;
    }

    public boolean registerUser(User user){
        if(user == null) return false;

        if(library.getUsers().containsKey(user.getUserId())) return false;

        library.getUsers().put(user.getUserId(), user);
        return true;
    }

    public void addBook(Book book) throws IllegalArgumentException{
        if(book == null) throw new IllegalArgumentException("Book is empty");

        library.addBook(book);

//        if(book == null || book.getBookId() == null) throw new IllegalArgumentException("book or bookId empty");
//        Map<String, Book> books = library.getBooks();
//        if(books.containsKey(book.getBookId())) throw new IllegalArgumentException("Book with same bookId exists");
//        books.put(book.getBookId(), book);
    }

    public void borrowBook(String userId, String bookId) throws IllegalArgumentException{
        User user = library.getUsers().get(userId);
        Book book = library.getBooks().get(bookId);

        if(user == null || book == null) throw new IllegalArgumentException("User or Book does not exist");

        if(!book.getAvailable()) throw new IllegalArgumentException("book to borrow is not available");
        List<Book> borrowedBooks = user.getBorrowedBooks();
        if(borrowedBooks.size() >= MAX_BORROW_LIMIT) throw new IllegalArgumentException("Exceeds the max book a user can borrow ie: "+MAX_BORROW_LIMIT);


        book.setAvailable(false);
        user.getBorrowedBooks().add(book);
        System.out.println("User: "+userId+" borrowed book: "+bookId);
    }

    public void returnBook(String userId, String bookId) throws IllegalArgumentException{
        User user = library.getUsers().get(userId);
        Book book = library.getBooks().get(bookId);

        if(user == null || book == null) throw new IllegalArgumentException("User or Book does not exist");

        if(!user.getBorrowedBooks().contains(book)) throw new IllegalArgumentException("The user has not borrowed this book with ID:" + bookId);

        book.setAvailable(true);
        user.removeFromBorrowedBooks(book);
        System.out.println("User: "+userId+" returned book with ID: "+bookId);
    }
}
