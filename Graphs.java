import javafx.concurrent.Task;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.LineChart;
import org.json.JSONObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * Abstract base class for creating graphs of pollution data.
 * Provides common functionality for loading data and creating series for a line chart.
 * Subclasses must implement the performCalculation method to specify the data to be graphed.
 *
 *  @author Mohammed Al-Amin
 * @version 2025-03-23
 */
public abstract class Graphs {
    protected JSONObject data; // Stores the JSON data used to populate the graph.
    protected List<String> years = Arrays.asList("2018", "2019", "2020", "2021", "2022", "2023"); // List of years to be displayed on the graph.

    protected abstract JSONObject performCalculation();

    /**
     * Creates a Task to fetch the graph data.
     * The task calculates and caches the data if it is not already present.
     *
     * Created by Mahdi Razzaque
     *
     * @return A Task that will return a JSONObject containing the data for the graph.
     */
    public Task<JSONObject> getDataTask() {
        return new Task<>() {
            @Override
            protected JSONObject call() {
                if (data == null) {
                    data = performCalculation(); // Perform calculation if it has not already happened
                }
                return data;
            }
        };
    }

    /**
     * Populates the provided LineChart with data.
     * Clears any existing data from the chart, creates the data series for each pollutant,
     * and adds the data to the chart.
     *
     * @param graphOfTrend The LineChart to populate with data.
     */
    protected void makeGraph(LineChart graphOfTrend) {
        graphOfTrend.getData().clear(); // Clear existing data

        HashMap<String, XYChart.Series> series = new HashMap<>(); // Create a map to store the series (pollutants)
        createSeries(series);

        addNo2Data(series.get("no2Series"));
        addPm25Data(series.get("pm25Series"));
        addPpm10Data(series.get("ppm10Series"));

        graphOfTrend.getData().addAll(series.get("no2Series"), series.get("pm25Series"), series.get("ppm10Series"));
    }

    /**
     * Creates the data series for each pollutant.
     * Initialises a XYChart.Series for no2, pm25, and ppm10, before adding each of these to series
     * @param series
     * @return the newly created series
     */
    protected HashMap createSeries(HashMap series){
        XYChart.Series<String, Number> no2Series = new XYChart.Series<>();
        XYChart.Series<String, Number> pm25Series = new XYChart.Series<>();
        XYChart.Series<String, Number> ppm10Series = new XYChart.Series<>();

        series.put("no2Series",no2Series);
        series.put("pm25Series",pm25Series);
        series.put("ppm10Series",ppm10Series);

        return series;
    }

    /**
     * Adds NO2 data to the provided series.
     * Retrieves the NO2 data from the JSON and adds it to the XYChart.Series for each year.
     *
     * @param no2Series The XYChart.Series to add the NO2 data to.
     */
    protected void addNo2Data(XYChart.Series no2Series) {
        JSONObject no2Data = data.getJSONObject("no2"); //get json for that series

        no2Series.setName("NO2"); //Set name as no2

        for(String year : years) { //Loop through each year
            no2Series.getData().add(new XYChart.Data<>(year, no2Data.getDouble(year))); //Add the datapoint to the no2Series
        }
    }

    /**
     * Adds PM25 data to the provided series.
     * Retrieves the PM25 data from the JSON and adds it to the XYChart.Series for each year.
     *
     * @param pm25Series The XYChart.Series to add the PM25 data to.
     */
    protected void addPm25Data(XYChart.Series pm25Series) {
        JSONObject pm25data = data.getJSONObject("pm25"); //get json for that series

        pm25Series.setName("PM25"); //Set name as pm25

        for(String year : years) { //Loop through each year
            pm25Series.getData().add(new XYChart.Data<>(year, pm25data.getDouble(year))); //Add the datapoint to the pm25Series
        }
    };

    /**
     * Adds PPM10 data to the provided series.
     * Retrieves the PPM10 data from the JSON and adds it to the XYChart.Series for each year.
     *
     * @param ppm10Series The XYChart.Series to add the PPM10 data to.
     */
    protected void addPpm10Data(XYChart.Series ppm10Series) {
        JSONObject pm10data = data.getJSONObject("pm10"); //get json for that series

        ppm10Series.setName("PPM10"); //Set name as ppm10

        for(String year : years) { //Loop through each year
            ppm10Series.getData().add(new XYChart.Data<>(year, pm10data.getDouble(year))); //Add the datapoint to the ppm10Series
        }
    };
}
