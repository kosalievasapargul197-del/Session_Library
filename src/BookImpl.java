public class BookImpl implements BookService{
    Book[] books = new Book[10];
    int count = 0;
    @Override
    public void addBookToLibrary(long libraryId, Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
            System.out.println("Book added to library " );
        } else {
            System.out.println("Library is full!");
        }
    }

    @Override
    public Book getBookById(long id) {
        for (int i = 0; i < count; i++) {
            if(books[i].getId()== id){
                return books[i];
            }
        }
        throw new BookException("Книга с таким айди не найдена!");
    }

    @Override
    public Book[] getAllBooks() {
        return books ;
    }

    @Override
    public void updateBook(long id, Book newBook) {
        Book oldBook = getBookById(id);
        oldBook.setBookName(newBook.getBookName());
        oldBook.setPrice(oldBook.getPrice());
        oldBook.setPublishedYear(newBook.getPublishedYear());
        oldBook.setGenre(newBook.getGenre());
        oldBook.setBooked(newBook.isBooked());
        System.out.println("Книга обновлена!");
    }

    @Override
    public void delete(long id) {
        for (int i = 0; i < count; i++) {
            if(books[i].getId() == id){
                for (int j = i; j < count-1; j++) {
                    books[j]=books[j+1];
                }
                books[count-1]=null;
                count--;
                System.out.println("Книга удалена!");
                return;
            }
        }
        throw new BookException("Книга с айди "+id+" не найдена!");
    }
}
