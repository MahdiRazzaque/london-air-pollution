import javafx.scene.input.MouseEvent;

/**
 * Handles mouse event coordinates and converts them to the application's coordinate system.
 *
 * @author  Ali Hussain
 * @version 2025-03-19
 */


public class CoordinateHandler {

    private double xCoord; // X-coordinate of the mouse event.
    private double yCoord; // Y-coordinate of the mouse event.
    private static CoordinateHandler instance;

    /**
     * Constructor for the CoordinateHandler.
     * Initialises xCoord and yCoord to 0.
     */
    private CoordinateHandler() {
        this.xCoord = 0;
        this.yCoord = 0;
    }

    public static CoordinateHandler getInstance() {
        if (instance == null) {
            instance = new CoordinateHandler();
        }

        return instance;
    }

    /**
     * Processes the raw mouse event coordinates and converts them
     * to the application's coordinate system.
     * The formulas convert the JavaFX coordinates from the map image
     * to the corresponding Easting and Northing coordinates.
     *
     * @param event The MouseEvent containing the raw X and Y coordinates.
     */
    public void processCoordinates(MouseEvent event) {

        xCoord = convertX(event.getX());
        yCoord = convertY(event.getY());

    }

    /**
     * Constructor for converting x to an appropriate value.
     *
     * @param x   The x value for the image view
     * @return converted value
     */
    private double convertX(double x) {
        return (x * ((double) 42903 /1024)) + 510400;
    }

    /**
     * Constructor for converting y to an appropriate value.
     *
     * @param y   The y value for the image view
     * @return converted value
     */

    private double convertY(double y) {
        return 193305 - (y * ((double) 24801 /630));
    }

    /**
     * Returns the processed X-coordinate.
     *
     * @return The calculated X-coordinate.
     */
    public double returnX() {
        return xCoord;
    }

    /**
     * Returns the processed Y-coordinate.
     *
     * @return The calculated Y-coordinate.
     */
    public double returnY() {
        return yCoord;
    }

    /**
     * Takes an x, y coordinates and checks if they are within
     * the range of the map image
     *
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if within the map image, false if not
     */
    public boolean isWithinRange(int x, int y) {
        return 510394 < x && x < 553297 && 168504 < y && y < 193305;
    }
    
}
