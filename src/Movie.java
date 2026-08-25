import java.util.ArrayList;
import java.util.List;

public class Movie extends Media {

    private int duration;

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user) {
        user.getPurchaseMediaList().add(this);
        System.out.println(user.getUsername() + " is watching \"" + getTitle() + "\".");
    }

    public List<Movie> recommendSimilarMovies(List<Movie> movieCatalog) {
        List<Movie> similar = new ArrayList<>();

        for (Movie m : movieCatalog) {
            if (m.getAuteur().equals(this.getAuteur()) && m != this) {
                similar.add(m);
            }
        }

        return similar;
    }

    @Override
    public String getMediaType() {
        if (duration >= 120) {
            return "Long Movie";
        }
        return "Movie";
    }

    @Override
    public String toString() {
        return super.toString() + ", Type: " + getMediaType() + ", Duration: " + duration + " min";
    }
}