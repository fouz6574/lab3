public class Novel extends Book {
    private String genre;

    public Novel() {}
    public Novel(String title, String auteur, String ISBN, double price, int quantityInStock, String genre) {
        super(title, auteur, ISBN, price, quantityInStock);
        this.genre = genre;
    }
    public String getMediaType() {
        if (getAverageRating() >= 4.5) return "Bestselling Novel";
        return "Novel";
    }
    public String toString() {
        return super.toString() + ", Genre: " + genre;
    }
}

