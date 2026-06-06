public class Book {
    private final String title;
    private final String bookId;
    private final String isbnId;
    private final String authorName;
    private boolean available;

    public Book(String title, String bookId, String isbnId, String authorName){
        this.title = title;
        this.bookId = bookId;
        this.isbnId = isbnId;
        this.authorName = authorName;
        this.available = true;
    }

    public boolean getAvailable(){
        return this.available;
    }

    public void setAvailable(boolean isAvailable){
        this.available = isAvailable;
        if(isAvailable){
            System.out.println("Book: "+this.bookId+" is available");
        }
        else {
            System.out.println("Book: " + this.bookId + " is borrowed");
        }
    }

    public String getBookId(){
        return this.bookId;
    }
}
