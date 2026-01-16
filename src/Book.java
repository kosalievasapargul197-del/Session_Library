import java.time.LocalDate;

public class Book {
    private long id;
    private String bookName;
    private double price;
    private LocalDate publishedYear;
    private Genre genre;
    private boolean isBooked;

    public Book(long id, String bookName, double price, LocalDate publishedYear, Genre genre, boolean isBooked) {
        this.id = id;
        this.bookName = bookName;
        this.price = price;
        this.publishedYear = publishedYear;
        this.genre = genre;
        this.isBooked = isBooked;
    }

    public Book() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(LocalDate publishedYear) {
        this.publishedYear = publishedYear;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", bookName='" + bookName + '\'' +
                ", price=" + price +
                ", publishedYear=" + publishedYear +
                ", genre=" + genre +
                ", isBooked=" + isBooked +
                '}';
    }
}
