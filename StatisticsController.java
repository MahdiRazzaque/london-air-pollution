import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.control.*;
import org.json.JSONObject;

import java.util.*;

/**
 * The statistic controller to visualise and analyse the data from the application.
 * This class utilises data parsed in from csv files to view trends and averages.
 * Buttons are for use to view different attributes of the application,
 * e.g the highest level of pollutants, the average as well as graphs for
 * visualisation
 *
 * @author Mohammed Al-Amin
 * @version 2025-03-23
 */
public class StatisticsController extends BaseController {
    //Instances of graphs
    private Graphs avgGraph;
    private Graphs sdGraph;

    //Field used to store the highest value of a dataset
    private double HIGHEST_POLLUTION = 0;

    private DataLoader loader;
    private static HashMap<String, DataSet> dataSets = new HashMap<>(); // Stores loaded data sets, keyed by pollutant name.
    private List<Double> values;

    //Combo Boxes
    @FXML private ComboBox<Integer> statisticsYearComboBox;
    @FXML private ComboBox<String> statisticsPollutantComboBox;
    @FXML private ComboBox<String> statisticsTrendComboBox;

    //Buttons
    @FXML private Button highestPollutionButton;
    @FXML private Button averageButton;
    @FXML private Button trendButton;

    //Graphs
    @FXML private LineChart<String, Number> graphOfAverageTrend;
    @FXML private LineChart<String, Number> graphOfSdTrend;

    //Calculators used
    AverageCalculator averageCalculator;

    /**
     * Controller instances
     */
    public StatisticsController(Button highestPollutionButton, Button averageButton,
                               Button trendButton, LineChart<String, Number> graphOfAverageTrend,
                                ComboBox<String> statisticsPollutantComboBox, ComboBox<Integer> statisticsYearComboBox,
                                ComboBox<String> statisticsTrendComboBox, LineChart<String, Number> graphOfSdTrend) {
        this.highestPollutionButton = highestPollutionButton;
        this.averageButton = averageButton;
        this.trendButton = trendButton;
        this.graphOfAverageTrend = graphOfAverageTrend;
        this.statisticsPollutantComboBox = statisticsPollutantComboBox;
        this.statisticsYearComboBox = statisticsYearComboBox;
        this.statisticsTrendComboBox = statisticsTrendComboBox;
        this.graphOfSdTrend = graphOfSdTrend;


    }

    /**
     * Initialises the StatisticsController.
     * This method sets the initial visibility of the graphs, the contents
     * of the combo boxes and the types of graph when running the
     * application.
     */
    @Override
    public void initialise() {
        // Initialise chart settings
        graphOfAverageTrend.setVisible(false);
        graphOfSdTrend.setVisible(false);

        //Adds the pollutants, years and trends to the combo boxes
        statisticsPollutantComboBox.getItems().addAll("no2", "pm25", "pm10"); // Add pollutant options.
        statisticsYearComboBox.getItems().addAll(2018, 2019, 2020, 2021, 2022, 2023); // Add year options.
        statisticsTrendComboBox.getItems().addAll("Average Trend","Standard Deviation Trend"); // Add trend options.

        statisticsPollutantComboBox.setValue("Select a Pollutant"); // Set default pollutant.
        statisticsYearComboBox.setValue(YearHandler.getInstance().getYear()); // Set default year.
        statisticsTrendComboBox.setValue("Select a Trend"); // Set default Trend.

        //Create instances of graphs
        avgGraph = new AverageGraph();
        sdGraph = new StandardDeviationGraph();

        averageCalculator = new AverageCalculator();
    }

    /**
     * Method executed when "Highest" button is clicked.
     * Receives the dataset to run through and finds the highest
     * level pollution for a pollutant.
     * Also, checks to see if a pollutant is chosen or not
     *
     * @param event when user clicks on button this is passed as the "event"
     */
    @FXML
    public void handleHighestPollutionButton(ActionEvent event) {
        //Receive respective dataset by loading the csv directory
        DataSet dataSet = passDataSet();

        //Check if value of pollutant combo box is null
        //if it is then display error alert
        checkPollutantComboBox();

        //Find the highest pollutant and display it from given dataset
        if (dataSet != null){
            HIGHEST_POLLUTION = 0; //resets the highest pollution for next use

            // Information alert to display statistics
            // Highest value in dataset is received along with location (x,y)
            StatisticsAlerts.displayHighest(searchHighest(dataSet));
        }
    }

    /**
     * Method loops through each datapoint of dataset and stores
     * the highest value along with its x and y coord into HashMap.
     *
     * @param dataSet the dataset to find the highest value from
     * @return HashMap of the highest value, x-coord, y-coord
     */
    public HashMap<String, Double> searchHighest (DataSet dataSet){
        //Create hashmap and x,y coords
        HashMap<String,Double> highest_X_Y = new HashMap<>();
        double xCoord = 0;
        double yCoord = 0;

        //for each loop for every datapoint in dataset
        for(DataPoint dataPoint: dataSet.getData() ){

            //Store the highest value and its x and y coordinate to hashmap
            if(dataPoint.value() > HIGHEST_POLLUTION){
                HIGHEST_POLLUTION = dataPoint.value();
                xCoord = dataPoint.x();
                yCoord = dataPoint.y();

            }
        }

        //Add results into the hashmap
        highest_X_Y.put("highest",HIGHEST_POLLUTION);
        highest_X_Y.put("x",xCoord);
        highest_X_Y.put("y",yCoord);
        return highest_X_Y;
    }

    /**
     * Method executed when average button is clicked.
     * An average for a specific pollutant and year is displayed
     *
     * @param event when user clicks on button this is passed as the "event"
     */
    @FXML
    public void handleAverageButton(ActionEvent event) {
        //If a pollutant hasn't been selected then display error alert
        if(getPollutantValue().equals("Select a Pollutant")){
            StatisticsAlerts.displayError();
            return;
        }

        // Update button text and start the task
        averageButton.setText("Calculating...");

        Task<JSONObject> task = averageCalculator.getDataTask();

        task.setOnSucceeded(e -> {
            // Runs on UI thread after task completes
            JSONObject data = task.getValue();

            //Display information alert with average statistics
            StatisticsAlerts.displayAverage(data.getJSONObject(getPollutantValue()).getDouble(getYearValue()));
            averageButton.setText("Average");
        });
        new Thread(task).start(); // Run task in background thread

    }

    /**
     *  Method executed when trend button clicked.
     *  Displays the graph depending on which trend is selected
     * @param event when user clicks on button this is passed as the "event"
     */
    @FXML
    public void handleTrendButton(ActionEvent event){
        // Displays an error alert when the current value of the combo
        // box hasn't been changed to select a trend
        if(statisticsTrendComboBox.getValue().equals("Select a Trend")){
            StatisticsAlerts.displayTrendError();
            return;
        }

        //Depending on the value, the respective graph is displayed
        // and the alternatives are hidden
        switch(statisticsTrendComboBox.getValue()) {
            //display trend graph and hide sd graph
            case "Average Trend":
                graphOfAverageTrend.setVisible(!graphOfAverageTrend.isVisible());
                graphOfSdTrend.setVisible(false);
                break;
            //display sd graph and hide average graph
            case "Standard Deviation Trend":
                graphOfSdTrend.setVisible(!graphOfSdTrend.isVisible());
                graphOfAverageTrend.setVisible(false);
        }

        //If there is a trend chosen/graph visible, graph is created
        if(graphOfAverageTrend.isVisible() || graphOfSdTrend.isVisible())
            populateTrendChart();
    }

    /**
     * Display respective graph.
     * When trend button is clicked, text set to "calculate"
     * and once graph is created, it is displayed and
     * text is set back to "trend"
     */
    private void populateTrendChart() {
        //Field to store the instance of the graph to display
        Graphs graphInstance;
        LineChart<String, Number> graphToShow;

        // Determine which graph to display
        switch (statisticsTrendComboBox.getValue()) {
            case "Average Trend":
                graphInstance = avgGraph;
                graphToShow = graphOfAverageTrend;
                break;
            case "Standard Deviation Trend":
                graphInstance = sdGraph;
                graphToShow = graphOfSdTrend;
                break;
            default:
                return;
        }

        // Update button text and start the task
        trendButton.setText("Calculating...");

        Task<JSONObject> task = graphInstance.getDataTask();
        task.setOnSucceeded(e -> {
            // Runs on UI thread after task completes
            graphInstance.makeGraph(graphToShow);
            trendButton.setText("Trend");
        });
        new Thread(task).start(); // Run task in background thread
    }

    /**
     * This method loads and returns the dataset for a given
     * pollutant and year
     * @return DataSet to retrieve statistics from
     */
    private DataSet passDataSet(){
        //returns dataset
        return Utils.loadDataSet(getPollutantValue(),getYearValue());
    }

    /**
     * @return pollutant value from combo box
     */
    public String getPollutantValue(){
        //Receives current value in combo box
        return statisticsPollutantComboBox.getValue(); //for a pollutant
    }

    /**
     * @return year value from combo box as a string
     */
    public String getYearValue(){
        //Receives current value in combo box
        return String.valueOf(statisticsYearComboBox.getValue()); // for the year
    }

    /**
     * checks to see if pollutant combo box value has changed
     * if it hasn't then an error alert is displayed
     */
    private void checkPollutantComboBox (){
        //Receives current value in combo boxes
        String pollutant = getPollutantValue(); //for a pollutant

        //Cases where null, display error alert
        if(pollutant.equals("Select a Pollutant")){
            StatisticsAlerts.displayError();
        }
    }
}