
public class HealthRecord {
    private int height;  // in cm

    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    private static int counter = 0;
    private static double averageHeight = 0.0;

    public HealthRecord(int height) {
        if (MIN_PERMITTED_HEIGHT <= height &&
                height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        counter++;
        averageHeight += (this.height - averageHeight) / counter;

        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }

        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        int oldHeight = this.height;

        if (MIN_PERMITTED_HEIGHT <= height &&
                height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        if (counter > 0) {
            averageHeight += (this.height - oldHeight) / counter;
        }

        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }

        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String displayClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }

}
