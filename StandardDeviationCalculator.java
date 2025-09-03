import java.util.List;
import java.lang.Math;

/**
 * Calculates the standard deviation of pollution levels for a given set of values.
 * Extends the BaseCalculator class and provides specific implementations for retrieving the calculation name
 * and performing the standard deviation calculation.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-23
 */
public class StandardDeviationCalculator extends BaseCalculator {

    /**
     * Gets the name of this calculation.
     *
     * @return The name "standard_deviation".
     */
    @Override
    protected String getCalculationName() {
        return "standard_deviation"; // Returns standard_deviation
    }

    /**
     * Performs the standard deviation calculation on a list of values.
     *
     * @param values The list of values to calculate the standard deviation from.
     * @param year   The year for which the calculation is being performed.
     * @return A string representing the standard deviation formatted to two decimal places, or null if there is not enough valid data.
     */
    @Override
    protected String performCalculation(List<Double> values, int year) {
        if (values.size() > 1) {
            double average = values.stream().mapToDouble(Double::doubleValue).average().orElse(Double.NaN);
            double variance = 0;
            for (Double value : values) {
                variance += Math.pow(value - average, 2);
            }
            double stdDev = Math.sqrt(variance / (values.size() - 1));
            return String.format("%.2f", stdDev); // Returns the standard deviation
        } else {
            System.out.println("Not enough valid data points to calculate standard deviation for year " + year + ".");
            return null; // Returns null if there's not enough data
        }
    }
}