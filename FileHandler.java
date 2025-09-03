import java.util.HashMap;

/**
 * Handles loading and managing data sets for different pollutants and years.
 * Uses a singleton pattern to ensure only one instance exists.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-19
 */
public class FileHandler {
    private static FileHandler instance; // Singleton instance of FileHandler.
    private final DataLoader dataLoader; // DataLoader instance to load data sets from files.
    public static HashMap<String, DataSet> dataSets = new HashMap<>(); // Stores loaded data sets, keyed by pollutant name.

    private boolean no2Enabled; // Flag indicating whether NO2 data set is enabled.
    private boolean pm25Enabled; // Flag indicating whether PM2.5 data set is enabled.
    private boolean pm10Enabled; // Flag indicating whether PM10 data set is enabled.

    /**
     * Private constructor for the FileHandler singleton.
     * Initialises pollutant enabled states to false and creates placeholders in the dataSets map.
     * Initialises the DataLoader instance.
     */
    private FileHandler() {
        this.no2Enabled = false; // Initialise NO2 data as disabled.
        this.pm25Enabled = false; // Initialise PM2.5 data as disabled.
        this.pm10Enabled = false; // Initialise PM10 data as disabled.

        dataSets.put("no2", null); // Initialise NO2 dataset placeholder with null.
        dataSets.put("pm25", null); // Initialise PM2.5 dataset placeholder with null.
        dataSets.put("pm10", null); // Initialise PM10 dataset placeholder with null.

        dataLoader = DataLoader.getInstance(); // Get the instance of the DataLoader.
    }

    /**
     * Gets the singleton instance of the FileHandler.
     * If an instance does not already exist, a new FileHandler is created.
     *
     * @return The FileHandler instance.
     */
    public static FileHandler getInstance() {
        if (instance == null) { // Check if an instance already exists
            instance = new FileHandler(); // Create a new instance if one doesn't exist
        }

        return instance; // Return the instance of FileHandler.
    }

    /**
     * Checks if NO2 data is enabled.
     *
     * @return True if NO2 data is enabled, false otherwise.
     */
    public boolean isNo2Enabled() {
        return no2Enabled;
    }

    /**
     * Checks if PM2.5 data is enabled.
     *
     * @return True if PM2.5 data is enabled, false otherwise.
     */
    public boolean isPm25Enabled() {
        return pm25Enabled;
    }

    /**
     * Checks if PM10 data is enabled.
     *
     * @return True if PM10 data is enabled, false otherwise.
     */
    public boolean isPm10Enabled() {
        return pm10Enabled;
    }

    /**
     * Toggles the enabled state of NO2 data.
     * If NO2 is enabled, the corresponding data set is loaded. If disabled, the data set is set to null.
     */
    public void toggleNo2Enabled() {
        no2Enabled = !no2Enabled; // Toggle the NO2 enabled state.

        if (no2Enabled) {
            updateDataSet("no2"); // Load the NO2 dataset.
        } else {
            dataSets.put("no2", null); // Clear the NO2 dataset.
        }

        System.out.println(dataSets); // Output the current state of the datasets (for debugging).
    }

    /**
     * Toggles the enabled state of PM2.5 data.
     * If PM2.5 is enabled, the corresponding data set is loaded. If disabled, the data set is set to null.
     */
    public void togglePm25Enabled() {
        pm25Enabled = !pm25Enabled; // Toggle the PM2.5 enabled state.

        if (pm25Enabled) {
            updateDataSet("pm25"); // Load the PM2.5 dataset.
        } else {
            dataSets.put("pm25", null); // Clear the PM2.5 dataset.
        }

        System.out.println(dataSets); // Output the current state of the datasets (for debugging).
    }

    /**
     * Toggles the enabled state of PM10 data.
     * If PM10 is enabled, the corresponding data set is loaded. If disabled, the data set is set to null.
     */
    public void togglePm10Enabled() {
        pm10Enabled = !pm10Enabled; // Toggle the PM10 enabled state.

        if (pm10Enabled) {
            updateDataSet("pm10"); // Load the PM10 dataset.
        } else {
            dataSets.put("pm10", null); // Clear the PM10 dataset.
        }

        System.out.println(dataSets); // Output the current state of the datasets (for debugging).
    }

    /**
     * Updates the DataSet for a given pollutant.
     * Uses the YearHandler to determine the current year and Utils to map the pollutant to the correct directory.
     * Loads the data file using the DataLoader and stores it in the dataSets map.
     *
     * @param pollutant The pollutant to update the data set for (e.g., "no2").
     */
    private void updateDataSet(String pollutant) {
        String year = String.valueOf(YearHandler.getInstance().getYear());

        dataSets.put(pollutant, Utils.loadDataSet(pollutant, year)); // Load data and store in dataSets.
    }

    /**
     * Updates all enabled data sets (NO2, PM2.5, PM10).
     * This method is called when the year changes to ensure the displayed data is current.
     */
    public void updateAllDataSets() {
        if (no2Enabled) {
            updateDataSet("no2");
        }
        if (pm25Enabled) {
            updateDataSet("pm25");
        }
        if (pm10Enabled) {
            updateDataSet("pm10");
        }

        System.out.println(dataSets); // Output the current state of the datasets (for debugging).
    }

    /**
     * Gets the map of loaded data sets.
     *
     * @return The map containing the loaded data sets, with pollutant names as keys.
     */
    public HashMap<String, DataSet> getDataSets() {
        return dataSets; // Returns the datasets
    }   }