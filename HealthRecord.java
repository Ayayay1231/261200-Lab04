// 680610762 Nititorn Sansri

public class HealthRecord {

    private int height;                             // Height in cm

    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Initialized inversely so the first record overwrites them
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    private static int counter = 0;                 // Count number of objects
    private static double averageHeight;             // Track average height

    public HealthRecord(int height) {
        setHeight(height);
        counter++;                                  // Increment after setHeight so counter matches n in the formula
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        // Validate range (excludes 30 and 275); use default if out of range
        if (height > MIN_PERMITTED_HEIGHT && height < MAX_PERMITTED_HEIGHT) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        // Update class-level tallest and shortest heights
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // Update average height (handle first entry)
        if (counter == 0) {
            averageHeight = this.height;
        } else {
            averageHeight = (averageHeight * counter + this.height) / (counter + 1);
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

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }
}