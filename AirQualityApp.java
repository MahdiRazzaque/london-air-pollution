import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import java.net.URL;
import java.util.Objects;

/**
 * The main application class for the London Air Quality application.
 * This class sets up the JavaFX stage and loads the initial FXML layout.
 *
 * @author Mahdi Razzaque
 * @version 2025-03-19
 */
public class AirQualityApp extends Application {

    /**
     * Starts the JavaFX application.
     * This method sets up the scene, loads the FXML, applies stylesheets,
     * and configures the stage. It handles potential errors during FXML loading.
     * @param stage The primary stage for this application.
     * @throws Exception If an error occurs during FXML loading or stage setup.
     */
    @Override
    public void start(Stage stage) throws Exception {
        URL fxmlLocation = getClass().getResource("./resources/base.fxml");
        if (fxmlLocation == null) {
            System.err.println("ERROR: Could not find base.fxml");
            System.exit(1);
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);
        Parent root = loader.load();

        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("./resources/styles.css")).toExternalForm());
        stage.setScene(scene);
        stage.setTitle("London Air Quality");

        stage.setFullScreen(false);
        stage.setResizable(false);

        stage.initStyle(StageStyle.DECORATED);

        stage.show();
    }
}