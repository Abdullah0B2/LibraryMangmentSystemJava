
package assignment1.cpcs203;

public class Book {
    
    //The variables that stored books information
    private  String isbn;
    private  String title;
    private  String author;
    private  int publishYear;
    
    //This the constructors, to stored books inforamtion for each object
    public Book(String isbn, String title, String author, int publishYear) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
    }

    
    //Here Getter and Setter for each variable, so I can return values in Main class and modifiy it
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    //toString method will print the all books information (ISBN , Title , Author , Publish Year)
    @Override
    public String toString() {
        
        StringBuilder s = new StringBuilder();
        s.append("ISBN= " + isbn + "\n");
        s.append("Title= "+ title +"\n");
        s.append("Author= " + author + "\n");
        s.append("Publish Year= " + publishYear + "\n" );
        
        return s.toString();
    
    }
}
