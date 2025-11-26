public class Main {
    public static void main(String[] args) {
        Library library = new Library("Biblioteca Central");

        Book b1 = new Book("El Quijote", "ISBN001", "Cervantes", 1605);
        Book b2 = new Book("Cien Años de Soledad", "ISBN002", "Gabriel García Márquez", 1967);
        Book b3 = new Book("1984", "ISBN003", "George Orwell", 1949);

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        System.out.println("Libros disponibles:");
        for (Book b : library.getAvailableBooks()) {
            System.out.println("- " + b.getTitle() + " (" + b.getAuthor() + ")");
        }

        System.out.println("\nBuscando '1984':");
        for (Book b : library.findBooksByTitle("1984")) {
            System.out.println("Encontrado: " + b.getTitle() + " de " + b.getAuthor());
        }

        library.removeBook("ISBN002");
        System.out.println("\nDespués de eliminar 'Cien Años de Soledad':");
        for (Book b : library.getAvailableBooks()) {
            System.out.println("- " + b.getTitle());
        }

        System.out.println("\nEstadísticas de la biblioteca:");
        System.out.println(library.getStatistics());

        Queue acquisitions = new Queue();
        acquisitions.enqueue(new Book("Ficciones", "ISBN004", "Jorge Luis Borges", 1944));
        acquisitions.enqueue(new Book("Rayuela", "ISBN005", "Julio Cortázar", 1963));

        System.out.println("\nPrimer libro en espera de catalogación:");
        Book next = acquisitions.peek();
        System.out.println(next.getTitle());

        Book processed = acquisitions.dequeue();
        library.addBook(processed);

        System.out.println("\nDespués de procesar adquisiciones:");
        for (Book b : library.getAvailableBooks()) {
            System.out.println("- " + b.getTitle());
        }
    }
}