import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.Arrays;
import java.util.List;

/**
 * Controls the application's menu bar, handling user interactions with menu items
 * such as quitting the application, switching panels, and displaying the about dialog.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-20
 */
public class MenuController extends BaseController {
    // File menu items
    private MenuItem quitMenuItem;

    // Panels menu items
    private MenuItem welcomePanelMenuItem;
    private MenuItem mapPanelMenuItem;
    private MenuItem statisticsPanelMenuItem;
    private MenuItem gridDataPanelMenuItem;

    // Help menu items
    private MenuItem aboutMenuItem;

    // Panels
    private Pane welcomePanel;
    private Pane mapPanel;
    private Pane statisticsPanel;
    private Pane gridDataPanel;

    private List<Pane> panels; // List of available panels

    /**
     * Constructor for the MenuController.
     * Initialises the menu items and panels that this controller manages.
     *
     * @param quitMenuItem               The MenuItem for quitting the application.
     * @param welcomePanelMenuItem       The MenuItem for showing the welcome panel.
     * @param mapPanelMenuItem           The MenuItem for showing the map panel.
     * @param statisticsPanelMenuItem    The MenuItem for showing the statistics panel.
     * @param gridDataPanelMenuItem      The MenuItem for showing the grid data panel.
     * @param aboutMenuItem              The MenuItem for showing the about dialog.
     * @param welcomePanel               The Pane for the welcome panel.
     * @param mapPanel                   The Pane for the map panel.
     * @param statisticsPanel            The Pane for the statistics panel.
     * @param gridDataPanel              The Pane for the grid data panel.
     */
    public MenuController(
            MenuItem quitMenuItem, MenuItem welcomePanelMenuItem, MenuItem mapPanelMenuItem,
            MenuItem statisticsPanelMenuItem, MenuItem gridDataPanelMenuItem, MenuItem aboutMenuItem,
            Pane welcomePanel, Pane mapPanel, Pane statisticsPanel, Pane gridDataPanel) {
        this.quitMenuItem = quitMenuItem;
        this.welcomePanelMenuItem = welcomePanelMenuItem;
        this.mapPanelMenuItem = mapPanelMenuItem;
        this.statisticsPanelMenuItem = statisticsPanelMenuItem;
        this.gridDataPanelMenuItem = gridDataPanelMenuItem;
        this.aboutMenuItem = aboutMenuItem;

        this.welcomePanel = welcomePanel;
        this.mapPanel = mapPanel;
        this.statisticsPanel = statisticsPanel;
        this.gridDataPanel = gridDataPanel;

        panels = Arrays.asList(welcomePanel, mapPanel, statisticsPanel, gridDataPanel);
    }

    /**
     * Initialises the MenuController.
     * Currently, this method performs no actions.
     */
    @Override
    public void initialise() {
        // No initialisation needed
    }

    /**
     * Handles the action to quit the application.
     *
     * @param event The ActionEvent triggered by clicking the quit menu item.
     */
    public void handleQuit(ActionEvent event) {
        Platform.exit(); // Exits the application.
    }

    /**
     * Handles the action to show the welcome panel.
     *
     * @param event The ActionEvent triggered by clicking the welcome panel menu item.
     */
    public void handleWelcomePanel(ActionEvent event) {
        showPanel(welcomePanel); // Show the welcome panel.
    }

    /**
     * Handles the action to show the map panel.
     *
     * @param event The ActionEvent triggered by clicking the map panel menu item.
     */
    public void handleMapPanel(ActionEvent event) {
        showPanel(mapPanel); // Show the map panel.
    }

    /**
     * Handles the action to show the statistics panel.
     *
     * @param event The ActionEvent triggered by clicking the statistics panel menu item.
     */
    public void handleStatisticsPanel(ActionEvent event) {
        showPanel(statisticsPanel); // Show the statistics panel.
    }

    /**
     * Handles the action to show the grid data panel.
     *
     * @param event The ActionEvent triggered by clicking the grid data panel menu item.
     */
    public void handleGridDataPanel(ActionEvent event) {
        showPanel(gridDataPanel); // Show the grid data panel.
    }

    /**
     * Handles the action to show the about dialog.
     *
     * @param event The ActionEvent triggered by clicking the about menu item.
     */
    public void handleAbout(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("London Air Pollution");
        alert.setContentText("This application displays air pollution data for London.\n" +
                "Version 0.01\n");
        alert.showAndWait(); // Show the about dialog.
    }

    /**
     * Shows the specified panel and hides all other panels.
     *
     * @param panel The Pane to be shown.
     */
    public void showPanel(Pane panel) {
        for(Pane pane : panels) {
            pane.setVisible(pane == panel); // Make the selected panel visible, hide the rest
        }
    }
}

