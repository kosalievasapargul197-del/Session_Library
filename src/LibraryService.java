public interface LibraryService {
    void createLibrary(Library library);
    Library getLibraryById(long id);
    Library[] getAllLibrary();
    void upDateLibrary(long id, Library newLibrary);
    void deleteLibrary(long id);
}
