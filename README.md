# London Air Quality Monitor

## Project Overview

The London Air Quality Monitor is a comprehensive JavaFX desktop application designed to visualise and analyse air pollution data across London. The application provides an interactive and user-friendly interface to explore historical and real-time air quality data, making it a powerful tool for understanding pollution trends in the city.

## Group Project for KCL Computer Science

This application was developed as a group project for the **Programming Practice and Applications (PPA)** module during the first year of the Computer Science BSc at **King's College London (KCL)**.

## Key Features

*   **Interactive Map:** A clickable map of London that displays detailed pollution data for specific coordinates.
*   **Historical Data Navigation:** Users can seamlessly browse through historical air pollution data from **2018 to 2023**.
*   **Multiple Pollutant Support:** Toggle between different key pollutants, including Nitrogen Dioxide (**NO₂**), fine particulate matter (**PM2.5**), and coarse particulate matter (**PM10**).
*   **Real-time Air Quality Data:** Fetch and display live pollution data for London by connecting to the WeatherAPI.
*   **Statistical Analysis Panel:**
    *   Calculate and display the **average pollution** for a selected pollutant and year.
    *   Identify the location with the **highest pollution level**.
    *   Visualise long-term trends with graphs for **average pollution** and **standard deviation** over the years.
*   **Colour-Coded Grid:** Overlay a visual grid on the map where colours represent the intensity of pollution (e.g., green for low, yellow for medium, red for high).
*   **Advanced Data Filtering:** Filter the map to show only the areas that meet specific pollution criteria (e.g., levels greater or less than a user-defined value).
*   **Specific Data Point Search:** A dedicated panel to look up pollution data for exact coordinates and compare the values between two different years.

## Interesting Techniques

The codebase employs several modern Java techniques to manage state and handle user interactions efficiently.

*   **Singleton Pattern**: Core manager classes like [`FileHandler.java`](./FileHandler.java), [`YearHandler.java`](./YearHandler.java), and [`CoordinateHandler.java`](./CoordinateHandler.java) are implemented as singletons. This ensures a single, globally accessible instance manages the application's state, such as loaded datasets and the selected year, preventing data duplication and ensuring consistency across different controllers.
*   **JavaFX for UI**: The user interface is built entirely with JavaFX. The layout is defined declaratively using FXML in [`resources/base.fxml`](./resources/base.fxml), which separates the UI structure from the application logic handled by controllers like [`MainViewController.java`](./MainViewController.java). UI components are styled using CSS located in [`resources/styles.css`](./resources/styles.css).
*   **Asynchronous API Calls**: Real-time pollution data is fetched using Java's built-in `HttpClient`. The [`APIController.java`](./APIController.java) makes asynchronous requests to the WeatherAPI, preventing the UI from freezing while waiting for the network response. The response is handled using `CompletableFuture` methods (`thenApply`, `thenAccept`, `exceptionally`), which is a clean way to process the result on the JavaFX application thread.

## Project Structure

```
.
├── UKAirPollutionData/
│   ├── NO2/
│   ├── pm2.5/
│   └── pm10/
├── resources/
│   └── images/
├── .gitattributes
├── .gitignore
├── AirQualityApp.java
└── ... (other root files)
```

*   **UKAirPollutionData/**: This directory contains the historical air pollution data, organised into subdirectories for each pollutant. The data files are in CSV format and are expected to be named by year (e.g., `2018.csv`).
*   **resources/**: Contains all non-code assets. This includes the FXML layout file, stylesheets, and any images used in the UI, such as the London map located in `resources/images/`.

## Libraries and Technologies

*   **[JavaFX](https://openjfx.io/)**: The entire graphical user interface is built using the JavaFX framework. It is used for creating the window, scenes, and all UI components.
*   **[org.json](https://github.com/stleary/JSON-java)**: The application uses this library to parse JSON data returned from the weather API. This lightweight library is effective for handling structured JSON.

## Setup and Running the Application

To run this application on your local machine, please follow these steps:

1.  **Clone the Repository:**
    ```bash
    git clone <repository-url>
    ```

2.  **Open in an IDE:**
    Open the project in an IDE that supports Java and JavaFX, such as IntelliJ IDEA, Eclipse, or BlueJ.

3.  **Configure JavaFX:**
    Ensure that you have the JavaFX SDK configured in your IDE and that the necessary VM options are set to run the application.

4.  **Set Up the API Key (Optional but Recommended):**
    The real-time pollution data feature requires an API key from [WeatherAPI](https://www.weatherapi.com/). To enable this feature:
    *   Sign up for a free API key on their website.
    *   Set an environment variable named `WEATHER_API_KEY` with the value of your key.
    *   If the API key is not provided, the real-time data feature will be disabled, but all other features of the application will remain functional.

5.  **Run the Application:**
    Execute the `Main.java` class to launch the application.