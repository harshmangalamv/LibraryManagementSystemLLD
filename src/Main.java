public class Main {
    public static void main(String[] args) {

        Library library = new Library();
        LibraryService libraryService = new LibraryService(library);

        User user1 = new User("u01", "harsh", "h@m.com");
        libraryService.registerUser(user1);

        Book book1 = new Book("GoF", "b01", "isbn01", "gang of fours");
        Book book2 = new Book("GoF", "b02", "isbn01", "gang of fours");
        Book book3 = new Book("GoF", "b03", "isbn01", "gang of fours");
        Book book4 = new Book("GoF", "b04", "isbn01", "gang of fours");
        libraryService.addBook(book1);
        libraryService.addBook(book2);
        libraryService.addBook(book3);
        libraryService.addBook(book4);

        libraryService.borrowBook("u01", "b01");
        libraryService.borrowBook("u01", "b02");
        libraryService.borrowBook("u01", "b03");
        libraryService.borrowBook("u01", "b04");
        libraryService.returnBook("u01", "b01");
        libraryService.borrowBook("u01", "b01");
    }
}
