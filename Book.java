public class Book {
    private String title;
    private double price;
    
    public Book (String t, double p) {
        this.title = t;
        this.price = p;
    }

    public String getTitle() {
        return this.title;
    }

    public String getBookInfo() {
        return this.title + " - " + this.price;
    }

    // this is a comment
}
