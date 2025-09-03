import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.Arrays;
import java.util.List;

/**
 * The main controller for the application's primary view.
 * This class controls the interaction between various sub-controllers and UI components,
 * managing the overall application flow and data presentation.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-20
 */
public class MainViewController {
    // Pollutant Buttons
    @FXML private Button no2Button;
    @FXML private Button pm25Button;
    @FXML private Button pm10Button;
    @FXML private Button currentPollutionDataButton;

    // Year Navigation
    @FXML private Button previousYearButton;
    @FXML private Label yearLabel;
    @FXML private Button nextYearButton;

    // Map Components
    @FXML private StackPane mapStackPane;
    @FXML private ImageView mapView;
    @FXML private SplitPane splitPane;
    @FXML private Pane labelPane;

    // Panels
    @FXML private Pane welcomePanel;
    @FXML private Pane mapPanel;
    @FXML private Pane statisticsPanel;
    @FXML private Pane gridDataPanel;

    // Filter Components
    @FXML private Button filterButton;
    @FXML private TextField filterInput;
    @FXML private Canvas gridDesign;
    @FXML private ComboBox<String> filterComboBox;

    // Menu Components
    @FXML private MenuItem quitMenuItem;
    @FXML private MenuItem welcomePanelMenuItem;
    @FXML private MenuItem mapPanelMenuItem;
    @FXML private MenuItem statisticsPanelMenuItem;
    @FXML private MenuItem gridDataPanelMenuItem;
    @FXML private MenuItem aboutMenuItem;

    //Statistic Panel
    @FXML private ComboBox<Integer> statisticsYearComboBox;
    @FXML private ComboBox<String> statisticsPollutantComboBox;
    @FXML private ComboBox<String> statisticsTrendComboBox;

    // Statistics Buttons
    @FXML private Button highestPollutionButton;
    @FXML private Button averageButton;
    @FXML private Button trendButton;

    // Trend Chart
    @FXML private LineChart<String, Number> graphOfAverageTrend;
    @FXML private LineChart<String, Number> graphOfSdTrend;

    // Grid Data Panel
    @FXML private ComboBox<String> pollutantComboBox;
    @FXML private ComboBox<Integer> yearComboBox;
    @FXML private TextField xCoordinateField;
    @FXML private TextField yCoordinateField;
    @FXML private Label resultsLabel;
    @FXML private CheckBox compareCheckBox;
    @FXML private ComboBox<Integer> comparisonYearComboBox;

    // Controller instances
    private PollutantButtonController pollutantButtonController;
    private YearNavigationController yearNavigationController;
    private MapInteractionController mapInteractionController;
    private StatisticsController statisticsController;
    private FilterMapController filterMapController;
    private MenuController menuController;
    private GridDataPanelController gridDataPanelController;
    private APIController apiController;
    private colourVisualController colourVisualController;

    /**
     * Initialises the MainViewController.
     * This method is automatically called after the FXML file has been loaded.
     * It initialises all sub-controllers, sets the main controller reference for each,
     * and calls the initialise method on each sub-controller.
     */

    @FXML
    public void initialize() {
        // Initialise controllers
        pollutantButtonController = new PollutantButtonController(no2Button, pm25Button, pm10Button);
        yearNavigationController = new YearNavigationController(previousYearButton, yearLabel, nextYearButton);
        mapInteractionController = new MapInteractionController(mapView, labelPane);
        statisticsController = new StatisticsController(
                highestPollutionButton, averageButton, trendButton,
                graphOfAverageTrend, statisticsPollutantComboBox, statisticsYearComboBox,
                statisticsTrendComboBox, graphOfSdTrend);
        menuController = new MenuController(
                quitMenuItem, welcomePanelMenuItem, mapPanelMenuItem, statisticsPanelMenuItem,
                gridDataPanelMenuItem, aboutMenuItem,
                welcomePanel, mapPanel, statisticsPanel, gridDataPanel);
        gridDataPanelController = new GridDataPanelController(
                pollutantComboBox, yearComboBox, xCoordinateField, yCoordinateField, resultsLabel,
                compareCheckBox, comparisonYearComboBox);
        apiController = new APIController(currentPollutionDataButton);
        colourVisualController = new colourVisualController(mapStackPane, mapView);
        filterMapController = new FilterMapController(gridDesign, filterComboBox);

        List<BaseController> controllers = Arrays.asList(
                pollutantButtonController, yearNavigationController,
                mapInteractionController, statisticsController,
                menuController, gridDataPanelController,
                apiController);


        filterInput.setText("Input a number here, then click the buttons below to filter!");

        // Set main controller reference to each controller
        controllers.forEach(controller -> controller.setMainViewController(this)); // Give each sub-controller a reference to this main controller

        // Initialise all controllers
        controllers.forEach(controller -> controller.initialise()); // Initialise each sub-controller

        // Use this to change the default panel on open
        menuController.showPanel(welcomePanel);

        StackPane.setAlignment(mapView, Pos.TOP_LEFT);
        StackPane.setAlignment(gridDesign, Pos.TOP_LEFT);

    }

    // Methods for pollutant buttons
    @FXML
    private void handleNo2Button(ActionEvent event) {
        pollutantButtonController.handleNo2Button(event);
    }

    @FXML
    private void handlePm25Button(ActionEvent event) {
        pollutantButtonController.handlePm25Button(event);
    }

    @FXML
    private void handlePm10Button(ActionEvent event) {
        pollutantButtonController.handlePm10Button(event);
    }

    // Methods for year navigation
    @FXML
    private void handlePreviousYearButton(ActionEvent event) {
        yearNavigationController.handlePreviousYearButton(event);
    }

    @FXML
    private void handleNextYearButton(ActionEvent event) {
        yearNavigationController.handleNextYearButton(event);
    }

    // Methods for statistics
    @FXML
    private void handleHighestPollutionButton(ActionEvent event) {
        statisticsController.handleHighestPollutionButton(event);
    }

    @FXML
    private void handleAverageButton(ActionEvent event) {
        statisticsController.handleAverageButton(event);
    }

    @FXML
    private void handleTrendButton(ActionEvent event) {
        statisticsController.handleTrendButton(event);
    }

    @FXML
    private void handleColourVisualButton(ActionEvent event) {
        colourVisualController.toggleGridVisibility();
    }

    @FXML
    private void handleFilterButton() {
        filterMapController.optionDecider(filterComboBox.getValue(), filterInput.getText());
    }


    // Method for map interaction
    @FXML
    public void handleMousePosition(MouseEvent event) {
        mapInteractionController.handleMousePosition(event);
    }

    // Method to clear all labels
    public void removeAllLabels() {
        mapInteractionController.removeAllLabels();
    }

    // Method to get and display current pollution data
    @FXML
    private void handleCurrentPollutionDataButton(ActionEvent event) {
        apiController.fetchAndDisplayPollutionData();
    }

    // Methods for menu items
    @FXML
    public void handleQuitMenuItem(ActionEvent event) {
        menuController.handleQuit(event);
    }

    @FXML
    public void handleWelcomePanelMenuItem(ActionEvent event) {
        menuController.handleWelcomePanel(event);
    }

    @FXML
    public void handleMapPanelMenuItem(ActionEvent event) {
        menuController.handleMapPanel(event);
    }

    @FXML
    public void handleStatisticsPanelMenuItem(ActionEvent event) {
        menuController.handleStatisticsPanel(event);
    }

    @FXML
    public void handleGridDataPanelMenuItem(ActionEvent event) {
        menuController.handleGridDataPanel(event);
    }

    @FXML
    public void handleAboutMenuItem(ActionEvent event) {
        menuController.handleAbout(event);
    }

    // Methods for Grid Data Panel
    @FXML
    public void handleGridDataSearch(ActionEvent actionEvent) {
        gridDataPanelController.handleGridDataSearch(actionEvent);
    }

    public colourVisualController getColourVisualController() {
        return colourVisualController;
    }

    public ImageView getMapView() {
        return mapView;
    }

//    public int updateProgressLabel(int num) {
//        if updateProgressLabel()
//    }
}