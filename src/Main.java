import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LibraryService libraryService = new LibraryImpl();
        BookService bookService = new BookImpl();
        Scanner scanner = new Scanner(System.in);
        while (true){
        System.out.println("""
                1.Create library
                2.Get all library
                3.Get by id
                4.Update library
                5.Delete library
                
                6.Add book to the library
                7.Get book by id
                8.Get all books
                9.Update book
                10.Delete book
                """);
        System.out.println("Your choice: ");
        int choice = new Scanner(System.in).nextInt();



            switch (choice) {
                case 1 -> {
                    Library library = new Library();
                    System.out.print("Write id: ");
                    library.setId(new Scanner(System.in).nextInt());
                    System.out.print("Write name: ");
                    library.setName(new Scanner(System.in).nextLine());
                    System.out.print("Write address: ");
                    library.setAddress(new Scanner(System.in).nextLine());
                    System.out.print("Write foundation year: ");
                    library.setFoundationDate(new Scanner(System.in).nextInt());
                    libraryService.createLibrary(library);
                    break;
                }

                case 2->{
                    System.out.println(Arrays.toString(libraryService.getAllLibrary()));
                }
                case 3->{
                    System.out.print("Enter library id: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(libraryService.getLibraryById(id));
                }
                case 4->{
                    Library library = new Library();
                    System.out.print("Enter library id to update: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    library.setName(new Scanner(System.in).nextLine());
                    System.out.print("Enter new address: ");
                    library.setAddress(new Scanner(System.in).nextLine());
                    System.out.print("Enter new foundation year: ");
                    library.setFoundationDate(new Scanner(System.in).nextInt());
                    libraryService.upDateLibrary(id,library);
                }
                case 5->{
                    System.out.print("Enter library id to delete: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    libraryService.deleteLibrary(id);
                }
                case 6->{
                    System.out.print("Enter library id to add book: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Entre book id: ");
                    long idBook = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Enter book name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter book price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter book published year: ");
                    String date = scanner.nextLine();
                    LocalDate publishDates = LocalDate.parse(date);
                    System.out.print("Enter book genre "+ Arrays.toString(Genre.values()));
                    String genreInput = scanner.nextLine().toUpperCase();
                    Genre genre = Genre.valueOf(genreInput);
                    System.out.println("Enter is book(true/false): ");
                    boolean isBook = scanner.nextBoolean();
                    scanner.nextLine();
                    Book book = new Book(idBook,name,price,publishDates,genre,isBook);
                    bookService.addBookToLibrary(id,book);


                }
            }
        }

    }
}