package nz.ac.auckland.se281.Reviews;

public class ExpertReview extends Review {
    private boolean wouldRecommend;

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
    }

    public boolean getRecommendation() {
        return this.wouldRecommend;
    }
    
    
}
