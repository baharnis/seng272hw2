import java.util.ArrayList;

public class SWSystem {
    private String name;
    private String category;
    private String version;
    private ArrayList<QualityDimension> dimensions = new ArrayList<>();

    public SWSystem(String name, String category, String version) {
        this.name = name;
        this.category = category;
        this.version = version;
    }

    public void addDimension(QualityDimension qd) {
        dimensions.add(qd);
    }

    public double calculateOverallScore() {
        double weightedSum = 0;
        double totalWeight = 0;
        for (QualityDimension qd : dimensions) {
            weightedSum += qd.calculateDimensionScore() * qd.getWeight();
            totalWeight += qd.getWeight();
        }
        return totalWeight == 0 ? 0 : weightedSum / totalWeight;
    }

    public QualityDimension findWeakestDimension() {
        if (dimensions.isEmpty()) return null;
        QualityDimension weakest = dimensions.get(0);
        for (QualityDimension qd : dimensions) {
            if (qd.calculateDimensionScore() < weakest.calculateDimensionScore()) {
                weakest = qd;
            }
        }
        return weakest;
    }

    public void printReport() {

        System.out.println("========================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + name + " " + version + " (" + category + ")");
        System.out.println("========================================\n");

        for (QualityDimension qd : dimensions) {

            System.out.println("--- " + qd.getName() + " [" + qd.getIsoCode() + "] (Weight: " + (int)qd.getWeight() + ") ---");

            for (Criterion c : qd.getCriteria()) {
                System.out.printf("%s: %.1f %s -> Score: %.1f (%s is better)\n",
                        c.getName(),
                        c.getMeasuredValue(),
                        c.getUnit(),
                        c.calculateScore(),
                        c.getDirection().equals("higher") ? "Higher" : "Lower");
            }

            System.out.printf(">> Dimension Score: %.1f/5 [%s]\n\n",
                    qd.calculateDimensionScore(),
                    qd.getQualityLabel());
        }

        double overall = calculateOverallScore();

        System.out.println("========================================");
        System.out.printf("OVERALL QUALITY SCORE: %.1f/5 [%s]\n",
                overall,
                getSystemLabel(overall));
        System.out.println("========================================\n");

        QualityDimension weakest = findWeakestDimension();
        if (weakest != null) {

            System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
            System.out.println("========================================");

            System.out.println("Weakest Characteristic : " + weakest.getName() + " [" + weakest.getIsoCode() + "]");

            double score = weakest.calculateDimensionScore();
            double gap = 5.0 - score;

            System.out.printf("Score: %.1f/5  |  Gap: %.1f\n", score, gap);
            System.out.println("Level: " + weakest.getQualityLabel());

            System.out.println(">> This characteristic requires the most improvement.");
            System.out.println("========================================");
        }
    }


    private String getSystemLabel(double score) {
        if (score >= 4.5) return "Excellent Quality";
        if (score >= 3.5) return "Good Quality";
        if (score >= 2.5) return "Needs Improvement";
        return "Poor Quality";
    }

    public String getName() { return name; }
    public ArrayList<QualityDimension> getDimensions() { return dimensions; }
}