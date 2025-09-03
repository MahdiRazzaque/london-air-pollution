import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

/**
 * Handles the map filter challenge task.
 * Allows users to filter the map by pollutant/value.
 *
 * @author Ali Hussain
 * @version 2025-03-20
 */

public class FilterMapController {

    // Used for drawing a cover
    private Canvas gridDesign;
    private GraphicsContext graphics;
    private ComboBox comboBox;

    // Used for accessing data from the spreadsheets
    private DataLoader loader;
    private DataPoint point;
    private DataSet set;

    // Used for managing the filter
    private boolean gridVisible;
    private String pollutant;
    private String year;
    private double num;
    private String option;

    /**
     * Constructor for the MapInteractionController.
     *
     * @param gridDesign  The canvas used to draw the filter on top.
     */
    public FilterMapController(Canvas gridDesign, ComboBox comboBox) {
        this.gridDesign = gridDesign; // Brings the canvas from the main class into this one
        this.comboBox = comboBox;
        graphics = gridDesign.getGraphicsContext2D(); // Creates a graphicsContext2D in order to draw ontop of the canvas
        gridVisible = false; // Grid is initially set as false
        loader = DataLoader.getInstance(); // Creates a data loader instance

        comboBox.getItems().addAll("Filter more than", "Filter less than");
    }



    /**
     * Constructor for the MapInteractionController.
     *
     * @param option   The option the user selected (from the high/low button)
     * @param txtNum The number the user has input from the text box.
     */

    public void optionDecider(String option, String txtNum) {
        this.option = option;

        graphics.clearRect(0, 0, 1024, 630); // Clears the canvas everytime the button(s) is clicked

        if (option == null)
        {
            displayComboBoxError();
            return;
        }



        try {
            num = Double.parseDouble(txtNum); // Converts the text from the input box into a double value
            if (num < 0) { // Checks if the number is a positive one, if not then produces an error and stops execution
                displayNumError();
                return;
            }
        }
        catch(Exception e) { // If the user has input a value that is not a number, then an error is produced and execution is stopped.
            displayNumError();
            return;
        }

        year = String.valueOf(YearHandler.getInstance().getYear()); // Get the current year which the user is inspecting

        // Check which poullutant is selected. Only one pollutant can be selected.
        // If nothing is selected, or multiple are, then an error message appears.
        if (FileHandler.getInstance().isNo2Enabled() && !FileHandler.getInstance().isPm10Enabled() && !FileHandler.getInstance().isPm25Enabled()) {
            pollutant = "no2";
            set = loader.loadDataFile(Utils.mapPollutantToDirectory(pollutant, year));
        } else if (FileHandler.getInstance().isPm10Enabled() && !FileHandler.getInstance().isNo2Enabled() && !FileHandler.getInstance().isPm25Enabled()) {
            pollutant = "pm10";
            set = loader.loadDataFile(Utils.mapPollutantToDirectory(pollutant, year));
        } else if (FileHandler.getInstance().isPm25Enabled() & !FileHandler.getInstance().isNo2Enabled() && !FileHandler.getInstance().isPm10Enabled()) {
            pollutant = "pm25";
            set = loader.loadDataFile(Utils.mapPollutantToDirectory(pollutant, year));
        } else {
            displayError();
            return;
        }


        // This is used to hide the canvas. Click it once and it hides, click it again and it filters according to the new settings.
        if (gridVisible) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Filter cleared");
            alert.setHeaderText("The fitler has been cleared");
            alert.showAndWait();
            gridVisible = false;
            gridDesign.setVisible(gridVisible);
            return;
        } else {
            gridVisible = true;
            gridDesign.setVisible(gridVisible);
        }

        // Now starts to load the filter
        drawFilter();
    }

    /**
     * Constructor for the drawing the filter.
     *
     */

    public void drawFilter() {

        // Loops through the entire grid, going up in 14x8 (since that is the proportion of each value)
        for (int x = 0; x < 1024; x += 14) {
            for (int y = 0; y < 630; y += 8) {

                // Maps the current coordinates to the corresponding easting/northing values
                double mappedX = Utils.roundToNearest500 (510400 + (x * 42903/1024));
                double mappedY = Utils.roundToNearest500(193305 - (y * 30801/630));

                // Used to loop through every data point
                for(DataPoint dp: set.getData()) {
                    // Checks every data point with the corresponding x and y. If there is a match, it moves onto the filtering.
                    // If no match, then it skips

                    if (dp.x() == mappedX && dp.y() == mappedY) {

                        // Checks to see if the user originally clicked "high" or "low" using variables from before
                        if (option.equals("Filter more than")) {
                            // Covers the corresponding square with white if neccessary.
                            if (dp.value() <= num) {
                                graphics.setFill(Color.WHITE);
                                graphics.fillRect(x, y, 14, 8);
                                break;
                            }
                        } else if (option.equals("Filter less than")) {
                            if (dp.value() >= num) {
                                graphics.setFill(Color.WHITE);
                                graphics.fillRect(x, y, 14, 8);
                                break;
                            }
                        }

                    }
                }

            }
        }

        displayLoadedMessage();

    }

    // All the alert messages.

    public void displayError() {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("No pollutant selected OR more than one is selected");
        alert.setContentText("Must select a poullutant or only select one\n" +
                "to filter the map\n");
        alert.showAndWait();
    }

    public void displayNumError() {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("ERROR");
        alert.setHeaderText("The textbox input is NOT a positive number");
        alert.setContentText("Please try again with a suitable input!");
        alert.showAndWait();
    }

    public void displayLoadedMessage() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Loaded!");
        alert.setHeaderText("The data has been loaded!");
        alert.showAndWait();
    }

    public void displayComboBoxError() {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Selection error!");
        alert.setHeaderText("You have not selected what filter to use!");
        alert.showAndWait();
    }


}
