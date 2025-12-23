package library;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        lib.addBook(new Book(1, "Война и мир", "Л.Н. Толстой", 1869, "978-5"));
        lib.addBook(new Book(2, "Преступление и наказание", "Ф.М. Достоевский", 1866, "978-6"));

        lib.borrowBook(1);
        lib.returnBook(1);
        lib.printOperationLog();
    }
}
