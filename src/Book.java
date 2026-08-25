import java.util.ArrayList;

public class Book extends Media{

    private int stock;
    private ArrayList<Review> review;

    public Book(String title, String auteur, String ISBN, double price, int stock, ArrayList<Review> review) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.review = review;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public ArrayList<Review> getReview() {
        return review;
    }

    public void setReview(ArrayList<Review> review) {
        this.review = review;
    }

    public void addReview(Review review) {
        this.review.add(review);
    }

    public double getAverageRating() {
        double sum = 0;
        int counter = 0;
        double average;

        for (Review r : review) {
            sum += r.getRating();
            counter++;
        }

        average = (sum / counter);

        return average;
    }

    public void purchase(User user) {
        if (stock <= 0) {
            System.out.println("Sorry the \"" + super.getTitle() + "\" is out of stock!");
            return;
        }

        stock--;

        user.getPurchaseMediaList().add(this);

        System.out.println(user.getUsername() + " purchased \"" + super.getTitle() + "\".");
    }

    public boolean isBestSeller() {
        return getAverageRating() >= 4.5;
    }

    public void restock(int quantity) {
        stock += quantity;
        System.out.println(quantity + " added. New stock for \"" + getTitle() + "\": " + stock);
    }

    @Override
    public String getMediaType() {
        if (getAverageRating() >= 4.5) {
            return "Bestselling Book";
        }
        return "Book";
    }

    @Override
    public String toString() {
        return super.toString() + ", Type: "
                + getMediaType() + ", Stock: " + stock;
    }
}
