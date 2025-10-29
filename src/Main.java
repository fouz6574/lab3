import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        User user1 = new User("Majd", "majd@email.com");
        User user2 = new User("Fouz", "fouz@email.com");

        Review r1 = new Review("majd", 5, "verygood");
      Review r2 = new Review("Fouz", 4, "Good");

        Book book1 = new Book("Java 101", "majd nasser", "ISBN001", 55.0, 10);
        book1.addReview(r1);
        book1.addReview(r2);

        Movie movie1 = new Movie("Titanic", "leonardo decapreo", "MOV123", 40.0, 150);
        Music music1 = new Music("Shape of You", "Ed Sheeran", "MUS456", 12.0, "Ed Sheeran");
        Novel novel1 = new Novel("The Lost City", "Sarah Collins", "NOV789", 30.0, 5, "Adventure");
        AcademicBook ab1 = new AcademicBook("Human Anatomy", "Dr. salha", "ACD910", 80.0, 3, "Biology");

        Store store = new Store();
        store.addUser(user1);
        store.addUser(user2);
        store.addMedia(book1);
        store.addMedia(movie1);
        store.addMedia(music1);
        store.addMedia(novel1);
        store.addMedia(ab1);

        System.out.println("user is");
        store.displayUsers();

        System.out.println("media is");
        store.displayMedia();

        System.out.println("sech is");
        store.searchBook("Java 101");

        System.out.println("cart is");
        user1.addToCart(book1);
        user1.addToCart(movie1);
        user1.checkout();

        System.out.println("type");
        System.out.println(book1.getMediaType());
        System.out.println(movie1.getMediaType());
        System.out.println(music1.getMediaType());
        System.out.println(novel1.getMediaType());
        System.out.println(ab1.getMediaType());
    }
}
