package nz.ac.auckland.se281.Reviews;

public class PublicReview extends Review {
    private boolean keepAnonymous;

    public PublicReview(String name, int rating, String comment, String activityId, String keepAnonymous) {
        super(name, rating, comment, activityId, "Public");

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

    
}
