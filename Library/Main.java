package OOPS_JAVA.Library;

public class Main {
    public static void main(String[] args) {
        LibraryDepartment cse = new LibraryDepartment("cse", 1);
        Book math = new Book("Kathy");
        Book java = new Book(cse,"cathy");
        Book python = new Book(new LibraryDepartment("ECE",2),"sierra");
        java.display();
        python.display();

    }
}
