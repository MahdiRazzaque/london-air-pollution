
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Popup;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import java.util.List;


/**
 * The grid handler class for the colour coded visuals task.
 * This class overlays a colour coded grid showing areas of high-low pollution
 *
 * @author Yasar Alam
 * @version 2025-03-20
 */
public class GridHandler {
    private static final int GRID_ROWS = 24;
    private static final int GRID_COLS = 41;

    private GridPane gridPane;
    private StackPane mapStackPane;
    private FileHandler fileHandler;
    private boolean isGridPaneAdded;
    private double currentMapWidth;
    private double currentMapHeight;
    private double cellWidth;
    private double cellHeight;


    /**
     * constructor for grid handler
     * @param mapStackPane the stack pane the grid is to be added to
     */
    public GridHandler(StackPane mapStackPane) {
        this.mapStackPane = mapStackPane;
        this.gridPane = new GridPane();
        this.isGridPaneAdded = false;

        fileHandler = FileHandler.getInstance();
    }

    /**
     * creates a grid of a given size and populates it with rectangles
     * @param mapWidth width of map
     * @param mapHeight height of map
     */
    public void createGrid(double mapWidth, double mapHeight) {

        this.currentMapWidth = mapWidth;
        this.currentMapHeight = mapHeight;

        this.cellWidth = mapWidth / GRID_COLS;
        this.cellHeight = mapHeight / GRID_ROWS;

        gridPane.setPrefSize(mapWidth, mapHeight);
        gridPane.setHgap(0);
        gridPane.setVgap(0);
        gridPane.setPadding(Insets.EMPTY);

        //real-world coordinate boundaries
        double realMinX = 510394;
        double realMaxX = 553297;
        double realMinY = 168504;
        double realMaxY = 193305;

        //Calculate step sizes in real coordinates
        double realStepX = (realMaxX - realMinX) / GRID_COLS;
        double realStepY = (realMaxY - realMinY) / GRID_ROWS;

        // Load the data for color-coding the grid
        FileHandler fileHandler = FileHandler.getInstance();
        //temporarily toggle buttons to load data sets
        //enable buttons only if they're disabled
        if (!fileHandler.isNo2Enabled()) fileHandler.toggleNo2Enabled();
        if (!fileHandler.isPm25Enabled()) fileHandler.togglePm25Enabled();
        if (!fileHandler.isPm10Enabled()) fileHandler.togglePm10Enabled();

        for (int row = 0; row < GRID_ROWS; row++) {
            for (int col = 0; col < GRID_COLS; col++) {

                // Real-world bounds of this cell
                double cellMinX = realMinX + col * realStepX;
                double cellMaxX = cellMinX + realStepX;
                double cellMaxY = realMaxY - row * realStepY;
                double cellMinY = cellMaxY - realStepY;

                Rectangle cell = new Rectangle(cellWidth,cellHeight);
                cell.setFill(Color.TRANSPARENT);
                cell.setStroke(Color.BLACK);
                cell.setStrokeWidth(1);

                // Calculate pollution averages
                double no2Avg = calculatePollutionForCell("no2", cellMinX, cellMinY, cellMaxX, cellMaxY);
                double pm25Avg = calculatePollutionForCell("pm25", cellMinX, cellMinY, cellMaxX, cellMaxY);
                double pm10Avg = calculatePollutionForCell("pm10", cellMinX, cellMinY, cellMaxX, cellMaxY);

                //colour depends on the highest pollutant
                double highest = Math.max(Math.max(no2Avg, pm25Avg), pm10Avg);
                if (highest != -1) {
                    cell.setStroke(getPollutionLevelColor(highest));
                }

                cell.setOnMouseClicked(event -> handleRectangleClick(cell));

                gridPane.add(cell, col, row);
            }
        }

        //disable buttons again
        fileHandler.toggleNo2Enabled();
        fileHandler.togglePm25Enabled();
        fileHandler.togglePm10Enabled();

        // Add the gridPane to the mapStackPane only if it hasn't been added before
        if (!isGridPaneAdded) {
            mapStackPane.getChildren().add(gridPane);
            isGridPaneAdded = true;
        }

        StackPane.setAlignment(gridPane, Pos.TOP_LEFT);
    }

    /**
     * Calculates the average pollution for the cell for a given pollutant.
     * @param pollutant the name of the pollutant to calculate for
     * @param minX      the minimum X-coordinate of the cell
     * @param minY      the minimum Y-coordinate of the cell
     * @param maxX      the maximum X-coordinate of the cell
     * @param maxY      the maximum Y-coordinate of the cell
     * @return the average pollution level for the cell, or -1 if no valid data points are found
     */
    private double calculatePollutionForCell(String pollutant, double minX, double minY, double maxX, double maxY) {
        DataSet dataSet = fileHandler.getDataSets().get(pollutant);
        if (dataSet == null) {
            return -1; // No data available
        }

        List<DataPoint> dataPoints = dataSet.getData();
        double sum = 0;
        int count = 0;

        for (DataPoint dataPoint : dataPoints) {
            double x = dataPoint.x();
            double y = dataPoint.y();

            // Check if the data point is within the cell and has a valid value
            if (x >= minX && x <= maxX && y >= minY && y <= maxY && dataPoint.value() != -1) {
                sum += dataPoint.value();
                count++;
            }
        }

        return (count > 0) ? sum / count : -1; // Return average or -1 if no valid data points
    }

    /**
     *displays popup when a rectangle is clicked
     * stats displayed depends on which pollutant buttons are toggled
     * @param cell the rectangle that is being clicked
     */
    private void handleRectangleClick(Rectangle cell) {
        // Get the bounds of the clicked cell in pixel coordinates
        double minX = cell.getLayoutX();
        double minY = cell.getLayoutY();
        double maxX = minX + cell.getWidth();
        double maxY = minY + cell.getHeight();

        // Convert pixel coordinates to data coordinates
        double dataMinX = pixelToDataX(minX);
        double dataMinY = pixelToDataY(maxY);
        double dataMaxX = pixelToDataX(maxX);
        double dataMaxY = pixelToDataY(minY);

        // Check if any pollutant button is enabled
        boolean noDataEnabled = !fileHandler.isNo2Enabled() && !fileHandler.isPm25Enabled() && !fileHandler.isPm10Enabled();

        // If no pollutant button is selected, show the "Select pollution data button" message
        if (noDataEnabled) {
            showPopup("Select pollution data button", cell);
            return;
        }

        // Calculate the average pollution for each enabled pollutant
        double no2Average = -1;
        double pm25Average = -1;
        double pm10Average = -1;

        if (fileHandler.isNo2Enabled()) {
            DataSet no2Data = fileHandler.getDataSets().get("no2");
            if (no2Data != null) {
                no2Average = calculatePollutionForCell("no2", dataMinX, dataMinY, dataMaxX, dataMaxY);
            }
        }
        if (fileHandler.isPm25Enabled()) {
            DataSet pm25Data = fileHandler.getDataSets().get("pm25");
            if (pm25Data != null) {
                pm25Average = calculatePollutionForCell("pm25", dataMinX, dataMinY, dataMaxX, dataMaxY);
            }
        }
        if (fileHandler.isPm10Enabled()) {
            DataSet pm10Data = fileHandler.getDataSets().get("pm10");
            if (pm10Data != null) {
                pm10Average = calculatePollutionForCell("pm10", dataMinX, dataMinY, dataMaxX, dataMaxY);
            }
        }

        // Display the averages in a popup
        showStatsPopup(no2Average, pm25Average, pm10Average, cell);
    }

    /**
     *returns the colour of the pollution level
     * @param pollutionLevel the average pollution level calculated for the cell
     * @return the colour corresponding to the pollution level
     */
    private Color getPollutionLevelColor(double pollutionLevel) {
        if (pollutionLevel < 20) {
            return Color.GREEN; // Low pollution
        } else if (pollutionLevel < 40) {
            return Color.YELLOW; // Medium pollution
        } else {
            return Color.RED; // High pollution
        }
    }

    /**
     *creates the popup with the stats
     * @param no2Average average pollution level of no2
     * @param pm25Average average pollution level of pm25
     * @param pm10Average average pollution level of pm10
     * @param cell the cell being clicked
     */
    private void showStatsPopup(double no2Average, double pm25Average, double pm10Average, Rectangle cell) {
        // Create a Popup to display stats
        Popup popup = new Popup();
        popup.setAutoHide(true); // Hide the popup when clicking outside

        VBox popupContent = new VBox(10);
        popupContent.setStyle("-fx-background-color: #f0f0f0; -fx-padding: 10px; -fx-border-color: black; -fx-border-width: 1px;");

        // Add labels for each pollutant's average
        if (no2Average != -1) {
            Label no2Label = new Label("NO2 Average: " + no2Average);
            popupContent.getChildren().add(no2Label);
        } else {
            Label no2Label = new Label("NO2: No data available for this cell");
            popupContent.getChildren().add(no2Label);
        }
        if (pm25Average != -1) {
            Label pm25Label = new Label("PM2.5 Average: " + pm25Average);
            popupContent.getChildren().add(pm25Label);
        } else {
            Label pm25Label = new Label("PM2.5: No data available for this cell");
            popupContent.getChildren().add(pm25Label);
        }
        if (pm10Average != -1) {
            Label pm10Label = new Label("PM10 Average: " + pm10Average);
            popupContent.getChildren().add(pm10Label);
        } else {
            Label pm10Label = new Label("PM10: No data available for this cell");
            popupContent.getChildren().add(pm10Label);
        }

        popup.getContent().add(popupContent);

        // Show the Popup near the clicked rectangle
        double popupX = cell.localToScreen(cell.getBoundsInLocal()).getMinX() + cell.getWidth();
        double popupY = cell.localToScreen(cell.getBoundsInLocal()).getMinY();
        popup.show(cell, popupX, popupY);
    }

    /**
     *displays popup for when no buttons are selected
     * @param message the message to be displayed
     * @param cell the cell which is clicked
     */
    private void showPopup(String message, Rectangle cell) {
        // Create a Popup to display stats
        Popup popup = new Popup();
        popup.setAutoHide(true); // Hide the popup when clicking outside

        VBox popupContent = new VBox(10);
        popupContent.setStyle("-fx-background-color: #f0f0f0; -fx-padding: 10px; -fx-border-color: black; -fx-border-width: 1px;");

        // Add the custom message
        Label messageLabel = new Label(message);
        popupContent.getChildren().add(messageLabel);

        popup.getContent().add(popupContent);

        // Show the Popup near the clicked rectangle
        double popupX = cell.localToScreen(cell.getBoundsInLocal()).getMinX() + cell.getWidth();
        double popupY = cell.localToScreen(cell.getBoundsInLocal()).getMinY();
        popup.show(cell, popupX, popupY);
    }

    /**
     * Getter for the grid pane.
     *
     * @return the grid pane
     */
    public GridPane getGridPane() {
        return gridPane;
    }

    /**
     * clears the grid and creates a new one with updated data sets
     * @param mapWidth width for grid
     * @param mapHeight height for grid
     */
    public void refreshGrid(double mapWidth, double mapHeight) {
        gridPane.getChildren().clear();
        createGrid(mapWidth, mapHeight);
    }

    /**
     * Converts pixel X to Easting using the actual map width.
     *
     * @param pixelX the pixel X-coordinate
     * @return the corresponding Easting value
     */
    public double pixelToDataX(double pixelX) {
        return pixelX * ((double) 42903 / currentMapWidth) + 510400;
    }

    /**
     * Converts pixel Y to Northing (inverted Y-axis) using the actual map height.
     *
     * @param pixelY the pixel Y-coordinate
     * @return the corresponding Northing value
     */
    public double pixelToDataY(double pixelY) {
        return 193305 - (pixelY * ((double) 24801 / currentMapHeight));
    }

    /**
     * Getter for the number of columns in the grid.
     *
     * @return the number of columns
     */
    public double getCols() {
        return GRID_COLS;
    }

    /**
     * Getter for the number of rows in the grid.
     *
     * @return the number of rows
     */
    public double getRows() {
        return GRID_ROWS;
    }

}