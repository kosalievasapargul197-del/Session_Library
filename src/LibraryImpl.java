public class LibraryImpl implements LibraryService {

    Library[] libraries = new Library[10];
    int count = 0;

    @Override
    public void createLibrary(Library library) {
        libraries[count++] = library;
    }

    @Override
    public Library getLibraryById(long id) {
        try {
            if (id < 0 || id == 0) {
                throw new RuntimeException("id не должен быть меньше нуля");
            }
            for (Library l : libraries) {
                if (l.getId() == id) {
                    return l;
                } else {
                    throw new NullPointerException("Такого айди нету!");
                }
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }


        for (int i = 0; i < count; i++) {
            if(libraries[i].getId() == id){
                return libraries[i];
            }
        }
        return null;
    }


    @Override
    public Library[] getAllLibrary() {
        return libraries;
    }

    @Override
    public void upDateLibrary(long id, Library newLibrary) {
        Library library = getLibraryById(id);

        library.setName(newLibrary.getName());
        library.setAddress(newLibrary.getAddress());
        library.setFoundationDate(newLibrary.getFoundationDate());
        library.setBooks(newLibrary.getBooks());
        library.setReaders(newLibrary.getReaders());
        System.out.println("Библиотека обновлена!");
    }

    @Override
    public void deleteLibrary(long id) {
        for (int i = 0; i < count; i++) {
            if(libraries[i].getId()==id){

                for (int j = i; j < count-1; j++) {
                    libraries[j] = libraries[j+1];
                }
                libraries[count-1]=null;
                count--;
                System.out.println("Библиотека удалена!");
                return;
            }
        }
    }

}
