import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {

    //Клас Book
    static class Book {
        private String title;
        private String author;
        private int year;

        public Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public int getYear() {
            return year;
        }

        @Override
        public String toString() {
            return "Назва: " + title + ", Автор: " + author + ", Рік: " + year;
        }
    }

    //Клас Library
    static class Library {
        private List<Book> books;

        public Library() {
            books = new ArrayList<>();
        }

        public void addBook(Book book) {
            books.add(book);
        }

        public List<Book> findBooks(Predicate<Book> filter) {
            List<Book> result = new ArrayList<>();
            for (Book b : books) {
                if (filter.test(b)) {
                    result.add(b);
                }
            }
            return result;
        }

        public void printAllBooks() {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    public static void main(String[] args) {
        Library library = new Library();

        //Додавання книг
        library.addBook(new Book("Мистецтво війни", "Сунь-цзи", -500));
        library.addBook(new Book("Кобзар", "Тарас Шевченко", 1840));
        library.addBook(new Book("1984", "Джордж Орвелл", 1949));
        library.addBook(new Book("Harry Potter", "J.K. Rowling", 1997));

        System.out.println("📚 Усі книги:");
        library.printAllBooks();

        //пошук книг після 1900 року
        System.out.println("\n📅 Книги після 1900 року:");
        List<Book> modernBooks = library.findBooks(b -> b.getYear() > 1900);
        modernBooks.forEach(System.out::println);

        //пошук книг автора
        System.out.println("\n✍️ Книги Тараса Шевченка:");
        List<Book> shevchenkoBooks = library.findBooks(b -> b.getAuthor().equalsIgnoreCase("Тарас Шевченко"));
        shevchenkoBooks.forEach(System.out::println);
    }
}
