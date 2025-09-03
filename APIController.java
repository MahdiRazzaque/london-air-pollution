import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.*;

/**
 * Controller for handling API requests to fetch real-time air quality data.
 * This class retrieves an API key from environment variables, constructs API requests,
 * and parses the JSON response to display pollution data.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-19
 */
public class APIController extends BaseController {
    private String API_KEY; // Stores the API key for accessing the weather API.
    private String API_URL; // Stores the URL for the weather API endpoint.
    private Button currentPollutionDataButton; // The button that triggers fetching current pollution data.

    /**
     * Constructor for the APIController.
     * @param currentPollutionDataButton The button used to trigger fetching current pollution data, disabled if no API key.
     */
    public APIController(Button currentPollutionDataButton) {
        this.currentPollutionDataButton = currentPollutionDataButton;
    }

    /**
     * Initialises the APIController.
     * Retrieves the API key from the "WEATHER_API_KEY" environment variable.
     * If the API key is missing, it displays an error alert and disables the currentPollutionDataButton.
     * Constructs the API URL using the retrieved API key.
     */
    @Override
    public void initialise() {
        // Retrieve the API key from the environment variable
        API_KEY = System.getenv("WEATHER_API_KEY");

        if(!checkAPIKey()) {
            showErrorAlert("The API key is missing. Please set the WEATHER_API_KEY environment variable.");
            currentPollutionDataButton.setDisable(true);
        }

        // Construct the API URL with the retrieved key
        API_URL = "http://api.weatherapi.com/v1/forecast.json?key=" + API_KEY + "&q=London&days=1&aqi=yes&alerts=no";
    }

    /**
     * Fetches and displays current pollution data from the WeatherAPI.
     * Checks for the API key; if missing, disables the trigger button and shows an error.
     * Sends an asynchronous request to the API and processes the response.
     * Displays the fetched data or shows an error message if fetching fails.
     */
    public void fetchAndDisplayPollutionData() {
        if(!checkAPIKey()) {
            currentPollutionDataButton.setDisable(true);
            showErrorAlert("The API key is missing. Please set the WEATHER_API_KEY environment variable.");
            return; // Exit if no API key
        }


        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .build();

        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)  // Extract the response body
                .thenAccept(this::parseAndDisplayData) // Parse and display on success
                .exceptionally(e -> { // Handle exceptions during the process
                    Platform.runLater(() -> showErrorAlert("Error: " + e.getMessage())); // Show error on UI thread
                    return null; // Required by exceptionally
                });
    }

    /**
     * Parses the JSON response from the WeatherAPI and displays the pollution data.
     * Extracts NO₂ PM2.5, and PM10 values and displays them in an alert dialog.
     * Handles cases where the API returns an error or air quality data is missing.
     *
     * @param jsonResponse The JSON response string from the WeatherAPI.
     */
    private void parseAndDisplayData(String jsonResponse) {
        JSONObject responseJson = new JSONObject(jsonResponse);

        // Check for API error
        if (responseJson.has("error")) {
            JSONObject error = responseJson.getJSONObject("error");
            String errorMessage = error.getString("message");
            Platform.runLater(() -> showErrorAlert("API Error: " + errorMessage));
            return; // Exit if API returned an error
        }

        // Check if the air quality data exists
        if (!responseJson.has("current") || !responseJson.getJSONObject("current").has("air_quality") ||
                responseJson.getJSONObject("current").getJSONObject("air_quality").isEmpty()) {
            Platform.runLater(()-> showErrorAlert("Could not obtain the air quality data."));
            return; // Exit if air quality data is missing
        }

        JSONObject airQuality = responseJson.getJSONObject("current").getJSONObject("air_quality");

        // Extract pollutant values, defaulting to -1 if not present
        double no2 = airQuality.has("no2") ? airQuality.getDouble("no2") : -1;
        double pm25 = airQuality.has("pm2_5") ? airQuality.getDouble("pm2_5") : -1;
        double pm10 = airQuality.has("pm10") ? airQuality.getDouble("pm10") : -1;

        // Display data in an alert dialog
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Current Air Quality");
            alert.setHeaderText("Real-time Pollution Levels in London");
            String content = String.format(
                    "NO₂: %.2f µg/m³\nPM2.5: %.2f µg/m³\nPM10: %.2f µg/m³",
                    no2, pm25, pm10
            );
            alert.setContentText(content);
            alert.showAndWait();
        });
    }

    /**
     * Displays an error alert with the given message.
     *
     * @param message The error message to display in the alert.
     */
    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Checks if the API key has been set.
     *
     * @return True if the API key is not null and not empty, false otherwise.
     */
    private boolean checkAPIKey() {
        // Check if the API key is missing or empty
        return API_KEY != null && !API_KEY.isEmpty();
    }
}

