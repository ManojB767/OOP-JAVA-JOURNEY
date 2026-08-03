package OOPS_JAVA.Library;

public class LibraryDepartment {
    String dept ;
    int depId;
    LibraryDepartment(LibraryDepartment other){
        this.dept=other.dept;
        this.depId=other.depId;
    }
    public LibraryDepartment(String dept, int depId) {
        this.dept = dept;
        this.depId = depId;
    }
    LibraryDepartment(){
        this.dept="";
        this.depId=-1;
    }
    void display(){
        System.out.println(this.dept);
        System.out.println(this.depId);
    }
}
class Book extends LibraryDepartment {
    String author;

    @Override
    void display() {
        super.display();
        System.out.println(this.author);
    }

    public Book(String dept, int depId, String author) {
        super(dept, depId);
        this.author = author;

    }public Book(LibraryDepartment other, String author) {
        super(other);
        this.author = author;

    }
 Book(){
        this.author="";
 }
    public Book(String author) {
        super();
        this.author = author;
    }
}


class TextBook extends Book{
    String subject;
    int lendTime;

    public TextBook(String dept, int depId, String author, String subject, int lendTime) {
        super(dept, depId, author);
        this.subject = subject;
        this.lendTime = lendTime;
    }

    public TextBook(String subject, int lendTime) {
        super();
        this.subject = subject;
        this.lendTime = lendTime;
    }

    public TextBook(String author, String subject, int lendTime) {
        super(author);
        this.subject = subject;
        this.lendTime = lendTime;
    }
}
