import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private String email;
    private List<Book> borrowedBooks;

    public User(String userId, String name, String email){
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getUserId(){
        return this.userId;
    }

    public String getName(){
        return this.name;
    }

    public String getEmail(){
        return this.email;
    }

    public List<Book> getBorrowedBooks(){
        return this.borrowedBooks;
    }

    public void removeFromBorrowedBooks(Book book){
        this.borrowedBooks.remove(book);
    }
}
