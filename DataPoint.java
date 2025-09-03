/**
 * Objects of class DataPoint hold one data point in the dataset. A data point
 * is a single value for one geographic location.
 *
 * The geographic location is provided in two ways:
 *
 *   - A gridcode. This is the UK grid code reference as defined by the UK
 *     Ordinance Survey National Grid
 *     (see https://www.ordnancesurvey.co.uk/documents/resources/guide-to-nationalgrid.pdf)
 *   - An x/y coordinate pair, representing Ordinance Survey National Grid Eastings and Northings
 *      (see https://getoutside.ordnancesurvey.co.uk/guides/beginners-guide-to-grid-references/)
 *
 * @author Michael Kölling and Mahdi Razzaque
 * @version 2025-03-19
 */
public record DataPoint(int gridCode, int x, int y, double value) {
    /**
     * Returns the grid code of this data point.
     *
     * @return The grid code.
     */
    public int gridCode() {
        return gridCode;
    }

    /**
     * Returns the x-coordinate of this data point.
     *
     * @return The x-coordinate.
     */
    public int x() {
        return x;

    }

    /**
     * Returns the y-coordinate of this data point.
     *
     * @return The y-coordinate.
     */
    public int y() {
        return y;
    }

    /**
     * Returns the pollution value of this data point.
     *
     * @return The pollution value.
     */
    public double value() {
        return value;
    }
}
