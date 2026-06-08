package training;

class Library {

    String libraryName = "City Library";

    Library() {
        System.out.println("Welcome to the Library!");
    }

    void showLocation() {
        System.out.println("This library is located in Mumbai");
    }
}

public class LibraryMain {

    public static void main(String[] args) {

        Library l = new Library();

        l.showLocation();
    }
}