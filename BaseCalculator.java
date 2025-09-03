import org.json.JSONObject;
import java.util.Arrays;
import java.util.List;

/**
 * Provides a base class for performing calculations on air pollution data.
 * Defines common data structures and methods for loading data, creating JSON results,
 * and iterating through pollutants and years. Abstract methods are defined for calculation name and calculation implementation.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-23
 */
public abstract class BaseCalculator {

    protected List<String> pollutants = Arrays.asList("NO2", "pm25", "pm10"); // List of pollutants to be calculated
    protected List<Integer> years = Arrays.asList(2018, 2019, 2020, 2021, 2022, 2023); // List of years to be calculated

    /**
     * Calculates the results for each pollutant and year.
     *
     * @return A JSONObject containing the calculation results, keyed by pollutant and year.
     */
    public JSONObject calculate() {
        JSONObject resultsJson = createBaseJson(); // Create the base JSON object.

        for (String pollutant : pollutants) { // Loop through each pollutant
            JSONObject pollutantData = new JSONObject();
            for (Integer year : years) { // Loop through each year
                List<Double> values = loadValues(pollutant, year);
                if (values != null) { //Check if the dataset could be loaded
                    String calculationResult = performCalculation(values, year);
                    if (calculationResult != null) { //Check if a calculation could occur
                        pollutantData.put(String.valueOf(year), calculationResult);
                    }
                }
            }
            resultsJson.put(pollutant.toLowerCase(), pollutantData);
        }
        return resultsJson;
    }

    /**
     * Creates the base JSON object with the calculation name.
     *
     * @return A JSONObject containing the calculation name.
     */
    protected JSONObject createBaseJson() {
        JSONObject resultsJson = new JSONObject();
        resultsJson.put("calculation", getCalculationName()); // Add calculation name
        return resultsJson;
    }

    /**
     * Loads the data values for a given pollutant and year.
     *
     * @param pollutant The pollutant to load data for (e.g., "no2").
     * @param year The year to load data for.
     * @return A list of Double values representing the pollution data, or null if the data set could not be loaded.
     */
    protected List<Double> loadValues(String pollutant, int year) {
        DataSet dataSet = Utils.loadDataSet(pollutant.toLowerCase(), String.valueOf(year));
        if (dataSet == null) { //Check that the dataset could load
            return null;
        }

        List<Double> values = new java.util.ArrayList<>();
        for (DataPoint dp : dataSet.getData()) {
            if (dp.value() == -1.0) continue; // Ignore missing values
            if (!CoordinateHandler.getInstance().isWithinRange(dp.x(), dp.y())) continue; // Skip values outside the map range

            values.add(dp.value());
        }

        return values;
    }

    protected abstract String getCalculationName();
    protected abstract String performCalculation(List<Double> values, int year);
}
