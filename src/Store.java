import java.util.ArrayList;

public class Store {

    private ArrayList<User> user;
    private ArrayList<Media> media;

    public Store(ArrayList<User> user, ArrayList<Media> media) {
        this.user = user;
        this.media = media;
    }

    public Store(User user, Media media) {
        this.user = new ArrayList<>();
        this.media = new ArrayList<>();
        this.user.add(user);
        this.media.add(media);
    }

    public ArrayList<User> getUser() {
        return user;
    }

    public void setUser(ArrayList<User> user) {
        this.user = user;
    }

    public ArrayList<Media> getMedia() {
        return media;
    }

    public void setMedia(ArrayList<Media> media) {
        this.media = media;
    }

    public void addUser(User user) {
        this.user.add(user);
    }

    public ArrayList<User> displayUsers() {
        return user;
    }

    public void addMedia(Media media) {
        this.media.add(media);
    }

    public ArrayList<Media> displayMedia() {
        return media;
    }


    public Book searchBook(String title) {
        for (Media m : media) {
            if (m instanceof Book && m.getTitle().equalsIgnoreCase(title)) {
                return (Book) m;
            }
        }
        return null;
    }
}
