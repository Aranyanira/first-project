package mock_training.live_coding;

import java.util.Objects;

public class Book {
        /*
    Сравнение двух объектов по equals
    Реализовать equals и hashCode в классе Book по полям title и author.
     */
    private String book;
    private String author;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book1 = (Book) o;
        return Objects.equals(book, book1.book) && Objects.equals(author, book1.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(book, author);
    }
}
