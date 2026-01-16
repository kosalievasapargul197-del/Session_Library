public interface BookService {
    void addBookToLibrary(long libraryId, Book book);
    Book getBookById(long id);
    Book[] getAllBooks();
    void updateBook(long id, Book newBook);
    void delete(long id);

}
