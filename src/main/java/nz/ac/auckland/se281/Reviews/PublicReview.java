package nz.ac.auckland.se281.Reviews;

public class PublicReview extends Review {
    private boolean keepAnonymous;

    public PublicReview(String name, int rating, String comment, boolean keepAnonymous) {
        super(name, rating, comment);
        this.keepAnonymous = keepAnonymous;
    }

    
}
