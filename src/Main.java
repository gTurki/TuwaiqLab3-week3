import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // ---------- Create Store ----------
        Store store = new Store(new ArrayList<User>(), new ArrayList<Media>());

        // ---------- Create Users ----------
        User user1 = new User("Turki", "Turki@mail.com", new ArrayList<Media>(), new ArrayList<Media>());
        User user2 = new User("nuha", "nuha@mail.com", new ArrayList<Media>(), new ArrayList<Media>());

        store.addUser(user1);
        store.addUser(user2);

        // ---------- Create Media ----------
        Novel novel = new Novel("Solo leveling", "Oda", "123-ABC", 12.99,
                5, new ArrayList<Review>(), "Adventure");

        AcademicBook academicBook = new AcademicBook("Solo Max", "Lee", "321-CBA", 23.90,
                3, new ArrayList<Review>(), "Computer Science");

        Movie movie1 = new Movie("Space Odyssey", "C. Nolan", "333-CCC", 12.50, 140);
        Movie movie2 = new Movie("Dream Chaser", "C. Nolan", "444-DDD", 9.99, 95);

        Music song1 = new Music("Night Drive", "DJ Wave", "555-EEE", 12.00, "DJ Wave");
        Music song2 = new Music("Ocean Sound", "DJ Wave", "666-FFF", 5.00, "DJ Wave");

        // ---------- Add Media to Store ----------
        store.addMedia(novel);
        store.addMedia(academicBook);
        store.addMedia(movie1);
        store.addMedia(movie2);
        store.addMedia(song1);
        store.addMedia(song2);

        System.out.println("===== Available Media =====");
        for (Media m : store.displayMedia()) {
            System.out.println(m);
        }

        // ---------- Reviews ----------
        novel.addReview(new Review("alice", 5, "Loved it!"));
        novel.addReview(new Review("bob", 4, "Pretty good."));

        academicBook.addReview(new Review("alice", 5, "Very helpful."));
        academicBook.addReview(new Review("bob", 5, "Great reference."));

        System.out.println("\n===== Reviews & Ratings =====");
        System.out.println(novel.getTitle() + " average rating: " + novel.getAverageRating());
        System.out.println(novel.getTitle() + " is bestseller? " + novel.isBestSeller());
        System.out.println(novel.getMediaType());

        System.out.println(academicBook.getTitle() + " average rating: " + academicBook.getAverageRating());
        System.out.println(academicBook.getTitle() + " is bestseller? " + academicBook.isBestSeller());
        System.out.println(academicBook.getMediaType());

        // ---------- Search ----------
        System.out.println("\n===== Search Book =====");
        Book found = store.searchBook("Intro to Java");
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Book not found.");
        }

        // ---------- Shopping Cart / Checkout ----------
        System.out.println("\n===== Shopping Cart & Checkout =====");
        user1.addToCart(novel);
        user1.addToCart(movie1);
        user1.addToCart(song1);

        System.out.println(user1.getUsername() + " cart before checkout: " + user1.getShoppingCart().size() + " item(s)");
        user1.checkOut();
        System.out.println(user1.getUsername() + " cart after checkout: " + user1.getShoppingCart().size() + " item(s)");
        System.out.println(user1.getUsername() + " purchased list: " + user1.getPurchaseMediaList().size() + " item(s)");
        System.out.println("Novel stock after checkout: " + novel.getStock());

        // ---------- Direct purchase() on a Book ----------
        System.out.println("\n===== Direct Book Purchase =====");
        academicBook.purchase(user2);
        System.out.println("AcademicBook stock after purchase: " + academicBook.getStock());

        // ---------- Restock ----------
        System.out.println("\n===== Restock =====");
        novel.restock(10);

        // ---------- Movie watch + recommendations ----------
        System.out.println("\n===== Watch & Recommend Movies =====");
        movie1.watch(user2);

        ArrayList<Movie> movieCatalog = new ArrayList<>();
        movieCatalog.add(movie1);
        movieCatalog.add(movie2);

        System.out.println("Movies similar to \"" + movie1.getTitle() + "\":");
        for (Movie m : movie1.recommendSimilarMovies(movieCatalog)) {
            System.out.println(" - " + m.getTitle());
        }

        // ---------- Music listen + playlist ----------
        System.out.println("\n===== Listen & Playlist =====");
        song1.listen(user1);

        ArrayList<Music> musicCatalog = new ArrayList<>();
        musicCatalog.add(song1);
        musicCatalog.add(song2);

        System.out.println("Playlist similar to \"" + song1.getTitle() + "\":");
        for (Music m : song1.generatePlaylist(musicCatalog)) {
            System.out.println(" - " + m.getTitle());
        }

        // ---------- Display Users ----------
        System.out.println("\n===== Registered Users =====");
        for (User u : store.displayUsers()) {
            System.out.println(u.getUsername() + " (" + u.getEmail() + ")");
        }
    }
}