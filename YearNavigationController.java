import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.util.Duration;

import java.util.Arrays;
import java.util.List;

/**
 * Manages the year navigation controls, allowing the user to increment and decrement the displayed year.
 * Updates the year label and interacts with the YearHandler to maintain the application's year state.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-20
 */
public class YearNavigationController extends BaseController {
    private Button previousYearButton; // The button to navigate to the previous year.
    private Label yearLabel; // The label displaying the current year.
    private Button nextYearButton; // The button to navigate to the next year.
    private YearHandler yearHandler; // Provides access to the year data and logic.

    /**
     * Constructor for the YearNavigationController.
     *
     * @param previousYearButton The button to navigate to the previous year.
     * @param yearLabel          The label displaying the current year.
     * @param nextYearButton     The button to navigate to the next year.
     */
    public YearNavigationController(Button previousYearButton, Label yearLabel, Button nextYearButton) {
        this.previousYearButton = previousYearButton;
        this.yearLabel = yearLabel;
        this.nextYearButton = nextYearButton;
    }

    /**
     * Initialises the YearNavigationController.
     * Gets the YearHandler instance and updates the year label with the current year.
     */
    @Override
    public void initialise() {
        yearHandler = YearHandler.getInstance(); // Get the instance of the year handler.
        updateYearLabel(); // Set the year label to match the current year.
    }

    /**
     * Handles the action when the previous year button is clicked.
     *
     * @param event The ActionEvent triggered by clicking the previous year button.
     */
    public void handlePreviousYearButton(ActionEvent event) {
        yearHandler.decrementYear(); // Decrement the year.
        updateYearLabel(); // Update the label.
        buttonPressed(); // Call a method to handle button presses, which clear labels and disables the button temporarily

    }

    /**
     * Handles the action when the next year button is clicked.
     *
     * @param event The ActionEvent triggered by clicking the next year button.
     */
    public void handleNextYearButton(ActionEvent event) {
        yearHandler.incrementYear(); // Increment the year.
        updateYearLabel(); // Update the label.
        buttonPressed(); // Call a method to handle button presses, which clear labels and disables the button temporarily
    }

    /**
     * Updates the year label with the current year from the YearHandler.
     */
    private void updateYearLabel() {
        yearLabel.setText(String.valueOf(yearHandler.getYear())); //Set the text to the selected year
    }

    /**
     * Temporarily disables the navigation buttons to prevent rapid year changes.
     */
    private void disableButtonsTemporarily() {
        List<Button> buttons = Arrays.asList(previousYearButton, nextYearButton);

        buttons.forEach(button -> button.setDisable(true)); // Disable all buttons.

        PauseTransition pause = new PauseTransition(Duration.millis(250)); // Create a pause transition for 250 milliseconds.
        pause.setOnFinished(e -> buttons.forEach(button -> button.setDisable(false))); // Re-enable after 250ms
        pause.play(); // Start the pause transition.
    }

    /**
     * Handles actions that should occur when a year button is pressed.
     * Clears existing labels and temporarily disables the buttons.
     */
    private void buttonPressed() {
        if (mainViewController != null) {
            mainViewController.removeAllLabels(); // Clear all labels.
        }
        disableButtonsTemporarily(); // Disable the buttons temporarily.
        // Refresh the grid
        if (mainViewController != null && mainViewController.getColourVisualController().getGridHandler() != null) {
            colourVisualController colourController = mainViewController.getColourVisualController();
            GridHandler gridHandler = colourController.getGridHandler();

            double mapWidth = mainViewController.getMapView().getFitWidth();
            double mapHeight = mainViewController.getMapView().getFitHeight();
            //image scale adjustment
            double widthAdjustment = (mapWidth/gridHandler.getCols()*2);
            double heightAdjustment = mapHeight/gridHandler.getRows();
            gridHandler.refreshGrid(mapWidth-widthAdjustment,mapHeight-heightAdjustment);
        }
    }
}