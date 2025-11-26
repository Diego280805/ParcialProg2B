public class Library {
    private String name;
    private LinkedList<Book> books;

    public Library(String name) {
        this.name = name;
        this.books = new LinkedList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public boolean removeBook(Book book) {
        return books.remove(book);
    }

    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getIsbn().equalsIgnoreCase(isbn)) return b;
        }
        return null;
    }

    public LinkedList<Book> findBooksByTitle(String title) {
        LinkedList<Book> result = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) result.add(b);
        }
        return result;
    }

    public LinkedList<Book> findBooksByAuthor(String author) {
        LinkedList<Book> result = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) result.add(b);
        }
        return result;
    }

    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> result = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.isAvailable()) result.add(b);
        }
        return result;
    }

    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> result = new LinkedList<>();
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (!b.isAvailable()) result.add(b);
        }
        return result;
    }

    public String getStatistics() {
        int total = books.size();
        int available = getAvailableBooks().size();
        int loaned = getLoanedBooks().size();
        return "Total: " + total + " | Disponibles: " + available + " | Prestados: " + loaned;
    }
}