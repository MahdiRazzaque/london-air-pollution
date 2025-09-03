/**
 * Provides utility methods for the application, such as rounding coordinates and mapping pollutants to directory paths.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-20
 */
public class Utils {
    /**
     * Rounds a number to the nearest 500.
     *
     * @param number The number to round.
     * @return The number rounded to the nearest 500.
     */
    public static Integer roundToNearest500(double number) {
        return Math.toIntExact(Math.round((number - 500) / 1000) * 1000 + 500); // Returns number rounded to nearest 500
    }

    /**
     * Maps a pollutant and year to the corresponding directory path.
     *
     * @param pollutant The pollutant (e.g., "no2", "pm25", "pm10").
     * @param year      The year.
     * @return The directory path for the given pollutant and year.
     */
    public static String mapPollutantToDirectory(String pollutant, String year) {
        String baseDirectory = "UKAirPollutionData/";
        String directory = null;

        switch (pollutant) {
            case "no2":
                directory = baseDirectory + "NO2/" + year + ".csv";
                break;
            case "pm25":
                directory = baseDirectory + "pm2.5/" + year + ".csv";
                break;
            case "pm10":
                directory = baseDirectory + "pm10/" + year + ".csv";
                break;
        }

        return directory; // Returns the directory
    }

    /**
     * Loads a DataSet for a given pollutant and year.
     *
     * @param pollutant The pollutant to load data for (e.g., "no2").
     * @param year      The year to load data for.
     * @return A DataSet object containing the loaded data, or null if the data set could not be loaded.
     */
    public static DataSet loadDataSet(String pollutant, String year) {
        String directory = mapPollutantToDirectory(pollutant, year);
        if (directory == null)
            return null; // Return null if directory is not valid

        return DataLoader.getInstance().loadDataFile(directory); //     Load the information from the directory if valid
    }
}