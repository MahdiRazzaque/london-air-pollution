import org.json.JSONObject;

/**
 * Creates a graph displaying the average pollution levels over time.
 * Extends the Graphs class and provides specific implementations for performing the calculation
 * using an AverageCalculator.
 *
 * @author Mohammed Al-Amin
 * @version 2025-03-23
 */
public class AverageGraph extends Graphs {
    protected AverageCalculator averageCalculator = new AverageCalculator(); // Calculator used to get average data

    /**
     * Implements the abstract method to perform the calculation.
     * Uses an AverageCalculator to perform the calculation and get the JSON data.
     *
     * @return A JSONObject containing data of the average
     */
    @Override
    protected JSONObject performCalculation() {
        return averageCalculator.calculate(); // get the averages
    }
}