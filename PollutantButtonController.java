import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.util.Duration;

import java.util.Arrays;
import java.util.List;

/**
 * Manages the interaction and state of the pollutant selection buttons (NO2, PM2.5, PM10).
 * This class handles button clicks to toggle pollutant data display and updates the button styles
 * to reflect the current selection.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-20
 */
public class PollutantButtonController extends BaseController {
    private Button no2Button; // The button for toggling NO2 data.
    private Button pm25Button; // The button for toggling PM2.5 data.
    private Button pm10Button; // The button for toggling PM10 data.
    private FileHandler fileHandler; // Provides access to the data loading and management.

    /**
     * Constructor for the PollutantButtonController.
     *
     * @param no2Button  The button for toggling NO2 data.
     * @param pm25Button The button for toggling PM2.5 data.
     * @param pm10Button The button for toggling PM10 data.
     */
    public PollutantButtonController(Button no2Button, Button pm25Button, Button pm10Button) {
        this.no2Button = no2Button;
        this.pm25Button = pm25Button;
        this.pm10Button = pm10Button;
    }

    /**
     * Initialises the PollutantButtonController.
     * Gets the FileHandler instance and updates the button colours based on the handler's state.
     */
    @Override
    public void initialise() {
        fileHandler = FileHandler.getInstance(); // Get the instance of the file handler.
        updateButtonColoursFromHandler(); // Set the button colours to match the current state.
    }

    /**
     * Handles the action when the NO2 button is clicked.
     *
     * @param event The ActionEvent triggered by clicking the NO2 button.
     */
    public void handleNo2Button(ActionEvent event) {
        togglePollutantButton(no2Button); // Toggle NO2 button
    }

    /**
     * Handles the action when the PM2.5 button is clicked.
     *
     * @param event The ActionEvent triggered by clicking the PM2.5 button.
     */
    public void handlePm25Button(ActionEvent event) {
        togglePollutantButton(pm25Button); // Toggle PM2.5 button
    }

    /**
     * Handles the action when the PM10 button is clicked.
     *
     * @param event The ActionEvent triggered by clicking the PM10 button.
     */
    public void handlePm10Button(ActionEvent event) {
        togglePollutantButton(pm10Button); // Toggle PM10 button
    }

    /**
     * Toggles the state of the specified pollutant button.
     *
     * @param button The button to toggle (NO2, PM2.5, or PM10).
     */
    private void togglePollutantButton(Button button) {
        buttonPressed(); // Call a method to handle button presses, which clear labels and disables the button temporarily

        if (button == no2Button) {
            fileHandler.toggleNo2Enabled(); // Toggle NO2 data.
        } else if (button == pm25Button) {
            fileHandler.togglePm25Enabled(); // Toggle PM2.5 data.
        } else if (button == pm10Button) {
            fileHandler.togglePm10Enabled(); // Toggle PM10 data.
        }

        updateButtonColoursFromHandler(); // Update colours
    }

    /**
     * Updates the colours of the pollutant buttons based on the enabled state of each pollutant
     * in the FileHandler.
     */
    public void updateButtonColoursFromHandler() {
        String defaultButtonStyle = "-fx-text-fill: black; -fx-border-color: black; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-radius: 5;";
        String toggledOnButtonStyle = "-fx-background-color: rgba(95, 216, 95, 0.73); -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-radius: 5;";

        if (fileHandler.isNo2Enabled()) {
            no2Button.setStyle(toggledOnButtonStyle); // Set NO2 button style if enabled.
        } else {
            no2Button.setStyle(defaultButtonStyle); // Set NO2 button style if disabled.
        }

        if (fileHandler.isPm25Enabled()) {
            pm25Button.setStyle(toggledOnButtonStyle); // Set PM2.5 button style if enabled.
        } else {
            pm25Button.setStyle(defaultButtonStyle); // Set PM2.5 button style if disabled.
        }

        if (fileHandler.isPm10Enabled()) {
            pm10Button.setStyle(toggledOnButtonStyle); // Set PM10 button style if enabled.
        } else {
            pm10Button.setStyle(defaultButtonStyle); // Set PM10 button style if disabled.
        }

        if (mainViewController != null) {
            mainViewController.removeAllLabels(); // Notify main controller to clear labels
        }
    }

    /**
     * Temporarily disables the pollutant buttons to prevent rapid toggling.
     */
    private void disableButtonsTemporarily() {
        List<Button> buttons = Arrays.asList(no2Button, pm25Button, pm10Button);

        buttons.forEach(button -> button.setDisable(true)); // Disable all buttons.

        PauseTransition pause = new PauseTransition(Duration.millis(250)); // Create a pause transition for 250 milliseconds.
        pause.setOnFinished(e -> buttons.forEach(button -> button.setDisable(false))); // Re-enable after 250ms
        pause.play(); // Start the pause transition.
    }

    /**
     * Handles actions that should occur when a pollutant button is pressed.
     * Clears existing labels and temporarily disables the buttons.
     */
    private void buttonPressed() {
        if (mainViewController != null) {
            mainViewController.removeAllLabels(); // Clear all labels.
        }
        disableButtonsTemporarily(); // Disable the buttons temporarily.
    }
}