import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.scene.control.Alert;
import org.json.JSONObject;

import java.util.HashMap;

/**
 * Alerts used for application. Specific alerts for certain scenarios
<<<<<<< Updated upstream
 *
 * @author Mohammed Al-Amin
 * @version 2025-03-23
=======
 * @author Mohammed Al-Amin
>>>>>>> Stashed changes
 */
public class StatisticsAlerts {

    /**
     * Displays error when pollutant isn't selected
     */
    public static void displayError(){
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Select a pollutant");
            alert.showAndWait();
        });
    }

    /**
     * Displays information alert for highest value, x and y values
     *
     * @param highest_X_Y the hashmap that has the highest and x and y values
     */
    public static void displayHighest(HashMap highest_X_Y){
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Highest Pollution");
            alert.setHeaderText("The highest pollution level for a pollutant");
            String content = "Highest Pollution: " + highest_X_Y.get("highest") + "\n" +
                    " at X-coordinate: " + highest_X_Y.get("x") + "\n" +
                    " at Y-coordinate: " + highest_X_Y.get("y");

            alert.setContentText(content);
            alert.showAndWait();
        });
    }

    /**
     *
     * Displays the information alert for average calculated
     * @param average the average calculated from dataset
     */
    public static void displayAverage(Double average){
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Average Pollution");
            alert.setHeaderText("The pollution average for a pollutant");
            String content = "Average: " + average;
            alert.setContentText(content);
            alert.showAndWait();
        });
    }

    /**
     * Display error alert when a trend isn't selected
     */
    public static void displayTrendError() {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Select a Trend");
            alert.showAndWait();
        });
    }
}
