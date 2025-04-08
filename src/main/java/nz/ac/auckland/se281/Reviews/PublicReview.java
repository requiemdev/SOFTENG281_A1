package nz.ac.auckland.se281.Reviews;

public class PublicReview extends Review {
    private boolean keepAnonymous;
    private boolean endorsed;

    public PublicReview(String name, int rating, String comment, String activityId, String reviewId, String keepAnonymous) {
        super(name, rating, comment, activityId, reviewId, "Public");
        this.endorsed = false;

        switch (keepAnonymous) {
            case "y":
                this.keepAnonymous = true;
                break;
            case "n":
                this.keepAnonymous = false;
                break;
            default:
                this.keepAnonymous = true;
                break;
        }

    }

    public void setEndorsed() {
        this.endorsed = true;
    }

    // Getter methods

    public boolean getEndorsedStatus() {
        return this.endorsed;
    }

    public String getName() {
        if (keepAnonymous) {
            return "Anonymous";
        }
        return this.name;
    }

    
}
