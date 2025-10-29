import java.util.ArrayList;

public class Store {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Media> mediaList = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }
    public void displayUsers() {
        for (User user : users) {
            System.out.println(user.getUsername());
        }
    }
    public void addMedia(Media media) {
        mediaList.add(media);
    }
    public void displayMedia() {
        for (Media m : mediaList) {
            System.out.println(m.toString());
        }
    }
    public void searchBook(String title) {
        for (Media m : mediaList) {
            if (m instanceof Book && m.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Book found: " + m.toString());
                return;
            }
        }
        System.out.println("Book not found");
    }
}
