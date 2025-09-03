/**
 * Manages the currently selected year for the application.
 * Uses a singleton pattern to ensure only one instance exists.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-20
 */
public class YearHandler {
    private static YearHandler instance; // Singleton instance of YearHandler.
    private int year; // The currently selected year.

    /**
     * Private constructor for the YearHandler singleton.
     *
     * @param startYear The initial year to set.
     */
    private YearHandler(int startYear) {
        setYear(startYear); // Sets the year
    }

    /**
     * Gets the singleton instance of the YearHandler.
     * If an instance does not already exist, a new YearHandler is created.
     *
     * @return The YearHandler instance.
     */
    public static YearHandler getInstance() {
        if (instance == null)
            instance = new YearHandler(2018); // Creates the YearHandler with 2018 as the starting year

        return instance; // Returns the instance
    }

    /**
     * Increments the year if it is not already the maximum year (2023).
     */
    public void incrementYear() {
        if (year + 1 > 2023) return; //If the incremented year is greater than 2023, do nothing
        year++; // Increments the year
        FileHandler.getInstance().updateAllDataSets(); // Updates all datasets to use the new year
    }

    /**
     * Decrements the year if it is not already the minimum year (2018).
     */
    public void decrementYear() {
        if (year - 1 < 2018) return; //If the decremented year is less than 2018, do nothing
        year--; // Decrements the year
        FileHandler.getInstance().updateAllDataSets(); // Updates all datasets to use the new year
    }

    /**
     * Gets the currently selected year.
     *
     * @return The currently selected year.
     */
    public int getYear() {
        return year; // Returns the year
    }

    /**
     * Sets the year, ensuring it is within the valid range (2018-2023).
     * If the year is outside this range, it will default to 2020.
     *
     * @param year The year to set.
     */
    private void setYear(int year) {
        this.year = (year < 2018 || year > 2023) ? 2020 : year; // If the year is less than 2018 or greater than 2023, set it to 2020, otherwise set it to the year
    }
}