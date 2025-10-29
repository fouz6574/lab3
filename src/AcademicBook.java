public class AcademicBook extends Book {
    private String subject;
    public AcademicBook() {}
    public AcademicBook(String title, String auteur, String ISBN, double price, int quantityInStock, String subject) {
        super(title, auteur, ISBN, price, quantityInStock);
        this.subject = subject;
    }
    public String getMediaType() {
        if (getAverageRating() >= 4.5) return "Bestselling AcademicBook";
        return "AcademicBook";
    }
    public String toString() {
        return super.toString() + ", Subject: " + subject;
    }
}
