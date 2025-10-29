import java.util.List;

public class Music extends Media {
    private String artist;

    public Music() {}
    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }
    public void listen(User user) {
        System.out.println(user.getUsername() + " is listening to " + getTitle());
    }
    public void generatePlaylist(List<Music> musicCatalog) {
        for (Music m : musicCatalog) {
            if (m.getAuteur().equals(this.getAuteur())) {
                System.out.println("Similar song: " + m.getTitle());
            }
        }
    }
    public String getMediaType() {
        if (getPrice() >= 10) return "Premium Music";
        return "Music";
    }
    public String toString() {
        return super.toString() + ", Artist: " + artist;
    }
}
