import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;


/**
 *Functionality for colour-coded grid button,
 * Allows grid to be toggled on and off
 *
 * @author Yasar Alam
 * @version 2025-03-20
 */
public class colourVisualController {

    private GridHandler gridHandler;
    private boolean gridVisible;

    @FXML
    private StackPane mapStackPane;
    private ImageView mapView;

    /**
     *constructor for colourVisualController
     * @param mapStackPane the stack pane the grid is overlaid on
     * @param mapView the map the grid is overlaid on
     */
    public colourVisualController(StackPane mapStackPane, ImageView mapView) {
        this.mapStackPane = mapStackPane;
        this.mapView = mapView;
        this.gridVisible = false;
    }

    /**
     * Toggles the visibility of the color-coded grid overlay.
     * If the grid is not yet created, it initialises the grid and adjusts its size
     * based on the dimensions of the map image.
     */
    public void toggleGridVisibility() {
        if (gridHandler == null) {
            gridHandler = new GridHandler(mapStackPane);

            double imageWidth = mapView.getBoundsInParent().getWidth();
            double imageHeight = mapView.getBoundsInParent().getHeight();

            //image scale adjustment
            double widthAdjustment = (imageWidth/gridHandler.getCols()*2);
            double heightAdjustment = imageHeight/gridHandler.getRows();



            // Create the grid with the loaded data
            gridHandler.createGrid(imageWidth- widthAdjustment, imageHeight- heightAdjustment);


        }

        // Toggle grid visibility
        gridVisible = !gridVisible;
        gridHandler.getGridPane().setVisible(gridVisible);
    }

    /**
     * Getter for the gridHandler.
     *
     * @return the current GridHandler instance
     */
    public GridHandler getGridHandler() {
        return gridHandler;
    }
}