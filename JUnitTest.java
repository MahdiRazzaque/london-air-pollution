import javafx.fxml.FXML;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import javax.swing.text.html.ImageView;
import javax.xml.crypto.Data;

import static org.junit.jupiter.api.Assertions.*;

class JUnitTest {

    /**
     * JUnit test for various features.
     *
     * @author Ali Hussain
     * @version 2025-03-19
     */

    @Test
    public void xLowestBoundsForMap()
    {
                // We are testing when x = 0 (clicking the far left corner)
        int positionOfX = 0;

        // Usually we would substitute positionOfX with event.getX() - but since we use JavaFX, this test will have us
        // pre-input the x value
        double xAfterUsingFormula = (positionOfX * ((double) 42903 /1024)) + 510400;

        // Now we use this formula (found in Utils) to round our number to a format compatible with the spreadsheet.
        double xAfterRounding = Utils.roundToNearest500(xAfterUsingFormula);

        // Run the test here. This should result in 510500 since is this is the minimum x value we represent using the London map
        assertEquals(510500, xAfterRounding);
    }

    @Test
    public void xHighestBoundsForMap()
    {
                // We are testing when x = 1024 (clicking the far right corner)
        int positionOfX = 1024; // We are testing when we click the

        // Usually we would substitute positionOfX with event.getX() - but since we use JavaFX, this test will have us
        // pre-input the x value
        double xAfterUsingFormula = (positionOfX * ((double) 42903 /1024)) + 510400;

        // Now we use this formula (found in Utils) to round our number to a format compatible with the spreadsheet.
        double xAfterRounding = Utils.roundToNearest500(xAfterUsingFormula);

        // Run the test here. This should result in 553500 since is this is the maximum x value we represent using the London map
        assertEquals(553500, xAfterRounding);
    }

    @Test
    public void yLowestBoundsForMap()
    {
                // We are testing when y = 0 (clicking the top)
        int positionOfY = 0;

        // Usually we would substitute positionOfY with event.getY() - but since we use JavaFX, this test will have us
        // pre-input the y value
        double yAfterUsingFormula = 193305 - (positionOfY * ((double) 24801/630));

        // Now we use this formula (found in Utils) to round our number to a format compatible with the spreadsheet.
        double yAfterRounding = Utils.roundToNearest500(yAfterUsingFormula);

        // This should result in 193500 since is this is the minimum y value we represent using the London map
        assertEquals(193500, yAfterRounding);
    }

    @Test
    public void yHighestBoundsForMap()
    {
               int positionOfY = 630;

        // Usually we would substitute positionOfY with event.getY() - but since we use JavaFX, this test will have us
        // pre-input the y value
        double yAfterUsingFormula = 193305 - (positionOfY * ((double) 24801/630));

        // Now we use this formula (found in Utils) to round our number to a format compatible with the spreadsheet.
        double yAfterRounding = Utils.roundToNearest500(yAfterUsingFormula);

        // This should result in 168500 since is this is the maximum y value we represent using the London map
        assertEquals(168500, yAfterRounding);

    }

    // Since we are working with JavaFX, we can't bring every UI aspect to the test. That is why we have redefined the same
    // method from the StatisticsController

    public double calcAverage(String pollutant, String year) {
        AverageCalculator averageCalculator = new AverageCalculator();
        JSONObject data = averageCalculator.calculate();

        return data.getJSONObject(pollutant).getDouble(year);
    }

    @Test
    public void averageForNO2in2018()
    {
        assertEquals(5.6, calcAverage("no2", "2018"));
    }

    @Test
    public void averageForNO2in2019()
    {
        assertEquals(5.7, calcAverage("no2", "2019"));
    }

    @Test
    public void averageForNO2in2020()
    {
        assertEquals(4.25, calcAverage("no2", "2020"));
    }
}










