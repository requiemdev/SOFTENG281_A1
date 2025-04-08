package nz.ac.auckland.se281.Reviews;

public class ExpertReview extends Review {
    private boolean wouldRecommend;
    private String image;
    private boolean hasImage;

    public ExpertReview(String name, int rating, String comment, String activityId, String reviewId, String wouldRecommend) {
        super(name, rating, comment, activityId, reviewId,"Expert");
        switch (wouldRecommend) {
            case "y":
                this.wouldRecommend = true;
                break;
            case "n":
                this.wouldRecommend = false;
                break;
            default:
                this.wouldRecommend = true;
                break;
        }
        this.image = "";
        this.hasImage = false;
    }

    public boolean hasImage() {
        return this.hasImage;
    }

    public void uploadImage(String image) {
        this.image = image;
        this.hasImage = true;
    }

    public String getImage() {
        return this.image;
    }

    public boolean getRecommendation() {
        return this.wouldRecommend;
    }
    
    
}
