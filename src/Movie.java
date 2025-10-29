import java.util.List;

public class Movie extends Media {
    private int duration;
    public Movie() {}
    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }
    public void watch(User user) {
        System.out.println(user.getUsername() + " is watching " + getTitle());
    }
    public void recommendSimilarMovies(List<Movie> movieCatalog) {
        for (Movie m : movieCatalog) {
            if (m.getAuteur().equals(this.getAuteur()) && !m.getTitle().equals(this.getTitle())) {
                System.out.println("Recommended: " + m.getTitle());
            }
        }
    }
    public String getMediaType() {
        if (duration >= 120) return "Long Movie";
        return "Movie";
    }
    public String toString() {
        return super.toString() + ", Duration: " + duration + " minutes";
    }
}
