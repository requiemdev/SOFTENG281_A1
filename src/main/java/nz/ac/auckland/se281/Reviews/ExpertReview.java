package nz.ac.auckland.se281.Reviews;

import java.util.ArrayList;

public class ExpertReview extends Review {
    private boolean wouldRecommend;
    private ArrayList<String> images;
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
        this.images = new ArrayList<String>();
        this.hasImage = false;
    }

    public boolean hasImage() {
        return this.hasImage;
    }

    public void uploadImage(String image) {
        this.images.add(image);
        this.hasImage = true;
    }

    public String getImage() {
        StringBuilder imageOutput = new StringBuilder();
        for (int i = 0; i < this.images.size(); i++) {
            imageOutput.append(this.images.get(i));
            if (i < this.images.size() - 1) {
                imageOutput.append(",");
            }
        }

        return imageOutput.toString();
    }

    public boolean getRecommendation() {
        return this.wouldRecommend;
    }
    
    
}
