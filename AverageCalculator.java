import javafx.concurrent.Task;
import org.json.JSONObject;

import java.util.List;

/**
 * Calculates the average pollution level for a given set of values.
 * Extends the BaseCalculator class and provides specific implementations for retrieving the calculation name
 * and performing the average calculation.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-23
 */
public class AverageCalculator extends BaseCalculator {
    private JSONObject data;
    /**
     * Gets the name of this calculation.
     *
     * @return The name "average".
     */
    @Override
    protected String getCalculationName() {
        return "average"; // Name of the calculation
    }

    /**
     * Performs the average calculation on a list of values.
     *
     * @param values The list of values to calculate the average from.
     * @param year   The year for which the calculation is being performed.
     * @return A string representing the average formatted to two decimal places, or null if there is no valid data.
     */
    @Override
    protected String performCalculation(List<Double> values, int year) {
        if (!values.isEmpty()) {
            double average = values.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
            return String.format("%.2f", average); // Returns the average with 2 decimal places.
        } else {
            System.out.println("No valid data found for calculation in " + year + ".");
            return null; // Returns null if data could not be found.
        }
    }

    public Task<JSONObject> getDataTask() {
        // Calculate and cache the data if not already present
        return new Task<>() {
            @Override
            protected JSONObject call() {
                if (data == null) {
                    // Calculate and cache the data if not already present
                    data = calculate();
                }
                return data;
            }
        };
    }

}