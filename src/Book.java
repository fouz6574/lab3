import java.util.ArrayList;

public class Book extends Media {
    private int quantityInStock;
    private ArrayList<Review> reviews = new ArrayList<>();

    public Book() {}
    public Book(String title, String auteur, String ISBN, double price, int quantityInStock) {
        super(title, auteur, ISBN, price);
        this.quantityInStock = quantityInStock;
    }
    public void addReview(Review review) {
        reviews.add(review);
    }
    public double getAverageRating() {
        if (reviews.isEmpty()) return 0.0;
        double total = 0;
        for (Review r : reviews) {
            total += r.getRating();
        }
        return total / reviews.size();
    }
    public boolean isBestSeller() {
        return getAverageRating() >= 4.5;
    }
    public void restock(int quantity) {
        quantityInStock += quantity;
    }
    public String getMediaType() {
        if (isBestSeller()) return "Bestselling Book";
        return "Book";
    }
    public String toString() {
        return super.toString() + ", Stock: " + quantityInStock;
    }
}
