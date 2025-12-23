package library;

import java.util.*;
import java.time.LocalDateTime;

public class Library {
    public String getStatistics() {
        long available = books.stream().filter(Book::isAvailable).count();
        return "Всего: " + books.size() + ", доступно: " + available + ", выдано: " + (books.size() - available);
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    }

    private List<Book> books = new ArrayList<>();
    private OperationLog log = new OperationLog();

    public void addBook(Book book) {
        books.add(book);
        log.add(OperationLog.OperationType.ADD_BOOK, "Добавлена: " + book.getTitle());
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    }

    public Book findBookById(int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    }

    public void borrowBook(int id) {
        Book b = findBookById(id);
        if (b != null && b.isAvailable()) {
            b.setAvailable(false);
            log.add(OperationLog.OperationType.BORROW, "Выдана: " + b.getTitle());
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
        }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    }

    public void returnBook(int id) {
        Book b = findBookById(id);
        if (b != null && !b.isAvailable()) {
            b.setAvailable(true);
            log.add(OperationLog.OperationType.RETURN, "Возвращена: " + b.getTitle());
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
        }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    }

    public void printOperationLog() {
        log.print();
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    }

    // =======================
    // NESTED + INNER CLASSES
    // =======================
    public static class OperationLog {

    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
        public enum OperationType { ADD_BOOK, BORROW, RETURN }

        public class Entry {
            private OperationType type;
            private LocalDateTime time;
            private String description;

            public Entry(OperationType type, String description) {
                this.type = type;
                this.description = description;
                this.time = LocalDateTime.now();
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
            }

            @Override
            public String toString() {
                return "[" + time + "] " + type + ": " + description;
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
            }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
        }

        private List<Entry> entries = new ArrayList<>();

        public void add(OperationType type, String description) {
            entries.add(new Entry(type, description));
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
        }

        public void print() {
            entries.forEach(System.out::println);
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
        }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
    public void removeBook(int id) { books.removeIf(b -> b.getId() == id); }
    public void updateBook(int id, Book newData) { removeBook(id); addBook(newData); }
}
