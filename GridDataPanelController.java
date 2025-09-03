import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import javax.xml.crypto.Data;
import java.util.Arrays;

/**
 * Controls the grid data panel, allowing users to search for pollution data by pollutant, year, and coordinates.
 * Supports comparing data between two different years.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-19
 */
public class GridDataPanelController extends BaseController {
    private ComboBox<String> pollutantComboBox; // Dropdown menu for selecting the pollutant (NO2, PM2.5, PM10).
    private ComboBox<Integer> yearComboBox; // Dropdown menu for selecting the year (2018-2023).
    private TextField xCoordinateField; // Text field for entering the X coordinate for the search.
    private TextField yCoordinateField; // Text field for entering the Y coordinate for the search.
    private Label resultsLabel; // Label to display the search results or error messages.

    private CheckBox compareCheckBox; // Checkbox to enable comparison with another year.
    private ComboBox<Integer> comparisonYearComboBox; // Dropdown menu for selecting the comparison year.

    private DataLoader dataLoader; // Instance of DataLoader to load the data sets.

    private String[] currentSearch = new String[5]; // Array to store the current search parameters to prevent redundant searches.

    /**
     * Constructor for the GridDataPanelController.
     * Initialises the UI components used for data searching and comparison.
     *
     * @param pollutantComboBox      The ComboBox for selecting the pollutant.
     * @param yearComboBox           The ComboBox for selecting the year.
     * @param xCoordinateField       The TextField for entering the X coordinate.
     * @param yCoordinateField       The TextField for entering the Y coordinate.
     * @param resultsLabel           The Label for displaying the search results.
     * @param compareCheckBox        The CheckBox to enable comparison with another year.
     * @param comparisonYearComboBox The ComboBox for selecting the comparison year.
     */
    public GridDataPanelController(
            ComboBox<String> pollutantComboBox, ComboBox<Integer> yearComboBox,
            TextField xCoordinateField, TextField yCoordinateField, Label resultsLabel,
            CheckBox compareCheckBox, ComboBox<Integer> comparisonYearComboBox) {
        this.pollutantComboBox = pollutantComboBox;
        this.yearComboBox = yearComboBox;
        this.xCoordinateField = xCoordinateField;
        this.yCoordinateField = yCoordinateField;
        this.resultsLabel = resultsLabel;
        this.compareCheckBox = compareCheckBox;
        this.comparisonYearComboBox = comparisonYearComboBox;
    }

    /**
     * Initialises the GridDataPanelController.
     * Populates the pollutant and year combo boxes with available options.
     * Sets the default values for the pollutant and year combo boxes.
     * Binds the visibility of the comparison year combo box to the state of the compare check box.
     * Initialises the DataLoader instance.
     */
    @Override
    public void initialise() {
        pollutantComboBox.getItems().addAll("NO2", "PM2.5", "PM10"); // Add pollutant options.
        yearComboBox.getItems().addAll(2018, 2019, 2020, 2021, 2022, 2023); // Add year options.
        comparisonYearComboBox.getItems().addAll(2018, 2019, 2020, 2021, 2022, 2023); // Add year options to comparison combo box.

        pollutantComboBox.setValue("NO2"); // Set default pollutant.
        yearComboBox.setValue(YearHandler.getInstance().getYear()); // Set default year.

        comparisonYearComboBox.visibleProperty().bind(compareCheckBox.selectedProperty()); // Bind visibility to checkbox.
        comparisonYearComboBox.managedProperty().bind(compareCheckBox.selectedProperty()); // Ensure it's removed from layout when not visible

        dataLoader = DataLoader.getInstance(); // Get DataLoader instance.

        /*
        Test coordinates
        NO2: 21.85 ug m-3
        PM25: 11.45 ug m-3
        PM10: 17.11 ug m-3 (gravimetric units)
        Grid Code: 767121
        X: 520500
        Y: 188500
         */
//        xCoordinateField.setText("520500");
//        yCoordinateField.setText("188500");
    }

    /**
     * Handles the grid data search action.
     * Retrieves the search parameters from the UI, validates them, and performs the data search.
     * Displays the results in the results label.
     *
     * @param event The action event triggered by the search button.
     */
    public void handleGridDataSearch(ActionEvent event) {
        String pollutant = pollutantComboBox.getValue();
        Integer mainYear = yearComboBox.getValue();
        String x = xCoordinateField.getText();
        String y = yCoordinateField.getText();

        if (mainYear == null) {
            resultsLabel.setText("Please select a year.");
            return; // Exit if no main year is selected
        }

        Integer comparisonYear = null;
        if (compareCheckBox.isSelected()) {
            comparisonYear = comparisonYearComboBox.getValue();
            if (comparisonYear == null) {
                resultsLabel.setText("Please select a comparison year.");
                return; // Exit if comparison is selected but no year is chosen
            }
        }

        if (x.isEmpty() || y.isEmpty()) {
            resultsLabel.setText("⚠ Please enter both X and Y coordinates");
            return; // Exit if coordinates are missing
        }

        // Stores current search values in an array
        String[] newSearch = {pollutant, String.valueOf(mainYear), x, y, String.valueOf(comparisonYear)};
        if (Arrays.equals(currentSearch, newSearch)) {
            return; // Exit if search parameters haven't changed. Prevents wasting resources on searching again
        } else {
            currentSearch = newSearch;
        }

        try {
            int xCoord = Integer.parseInt(x);
            int yCoord = Integer.parseInt(y);
            String pollutantKey = pollutant.toLowerCase().replaceAll("\\.", "");

            DataSet mainDataSet = Utils.loadDataSet(pollutantKey, String.valueOf(mainYear));
            if (mainDataSet == null) {
                resultsLabel.setText("ⓘ An error occurred, please try again");
                return; // Exit if there's an error loading data set
            }

            DataSet comparisonDataSet = null;
            if (comparisonYear != null) {
                comparisonDataSet = Utils.loadDataSet(pollutantKey, String.valueOf(comparisonYear));

                if (comparisonDataSet == null) {
                    resultsLabel.setText("ⓘ An error occurred, please try again");
                    return; // Exit if there's an error loading data set
                }
            }

            DataPoint mainDataPoint = findDataPoint(mainDataSet, xCoord, yCoord);
            DataPoint comparisonDataPoint = null;
            if (comparisonDataSet != null) {
                comparisonDataPoint = findDataPoint(comparisonDataSet, xCoord, yCoord);
            }

            StringBuilder resultText = new StringBuilder();
            resultText.append(String.format("Pollutant: %s\nCoordinates: X: %d, Y: %d\n", pollutant, xCoord, yCoord));

            if (mainDataPoint != null) {
                resultText.append(String.format("Year %d: %.2f %s\n", mainYear, mainDataPoint.value(), mainDataSet.getUnits()));
            } else {
                resultText.append(String.format("Year %d: Data not available\n", mainYear));
            }

            if (comparisonDataSet != null) {
                if (comparisonDataPoint != null) {
                    resultText.append(String.format("Year %d: %.2f %s\n", comparisonYear, comparisonDataPoint.value(), comparisonDataSet.getUnits()));
                    if (mainDataPoint != null) {
                        double difference = mainDataPoint.value() - comparisonDataPoint.value();
                        resultText.append(String.format("\nDifference: %.2f %s\n", difference, mainDataSet.getUnits()));
                    }
                } else {
                    resultText.append(String.format("Year %d: Data not available\n", comparisonYear));
                }
            }

            resultsLabel.setText(resultText.toString());

        } catch (NumberFormatException e) {
            resultsLabel.setText("⚠ Invalid coordinate format - numbers only"); //if the numbers are in the wrong format
        }
    }

    /**
     * Finds a data point in the given dataset that matches the specified coordinates.
     *
     * @param dataset The dataset to search within.
     * @param x       The X coordinate to search for.
     * @param y       The Y coordinate to search for.
     * @return The DataPoint object if found, otherwise null.
     */
    private DataPoint findDataPoint(DataSet dataset, int x, int y) {
        for (DataPoint dp : dataset.getData()) {
            if (dp.x() == x && dp.y() == y) {
                return dp; // Returns the DataPoint if X and Y match
            }
        }
        return null; // Returns null if no DataPoint matches the X and Y coordinates
    }    
}