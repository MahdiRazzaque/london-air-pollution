import org.json.JSONObject;

/**
 * Creates a graph displaying the standard deviation of pollution levels over time.
 * Extends the Graphs class and provides specific implementations for performing the calculation
 * using a StandardDeviationCalculator.
 *
 * @author Mohammed Al-Amin
 * @version 2025-03-23
 */
public class StandardDeviationGraph extends Graphs {
    protected StandardDeviationCalculator standardDeviationCalculator = new StandardDeviationCalculator(); // Calculator used to get standard deviation data

    /**
     * Implements the abstract method to perform the calculation.
     * Uses a StandardDeviationCalculator to perform the calculation and get the JSON data.
     *
     * @return A JSONObject containing data of the Standard Deviation.
     */
    @Override
    protected JSONObject performCalculation() {
        return standardDeviationCalculator.calculate(); // Get the calculation
    }
}
