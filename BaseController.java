import javafx.scene.layout.Pane;

/**
 * Base controller that provides common functionality for all controllers.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-19
 */
public abstract class BaseController {
    protected MainViewController mainViewController; // Reference to the main view controller.

    /**
     * Sets the main view controller.
     *
     * @param mainViewController The main view controller instance.
     */
    public void setMainViewController(MainViewController mainViewController) {
        this.mainViewController = mainViewController;
    }

    public abstract void initialise();
    
    /**
     * Utility method to clear any labels from a pane.
     */
    protected void clearLabels(Pane labelPane) {
        if (labelPane != null) {
            labelPane.getChildren().clear();
        }
    }
}